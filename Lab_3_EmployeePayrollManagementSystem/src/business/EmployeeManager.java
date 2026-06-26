/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business;

/**
 *
 * @author Minh
 */
import fileio.EmpFile;
import models.Employee;
import java.util.ArrayList;
import java.util.List;
import models.Role;

public class EmployeeManager implements IManager<Employee> {

    private List<Employee> list;
    private final EmpFile empFile;
    private boolean saved;

    public EmployeeManager() {
        this.list = new ArrayList<>();
        this.empFile = new EmpFile();
        this.saved = true;
    }

    @Override
    public List<Employee> getAll() {
        return this.list;
    }

    @Override
    public boolean isSaved() {
        return this.saved;
    }

    @Override
    public void setSaved(boolean saved) {
        this.saved = saved;
    }

    @Override
    public boolean readFromFile() {
        try {
            this.list = empFile.load();
            this.saved = true; // Nếu nạp thành công, đánh dấu đã lưu
            return true;       // Trả về true để Controller báo cáo thành công
        } catch (Exception e) {
            // Nếu có lỗi (file hỏng, sai định dạng...), xóa list để đảm bảo an toàn dữ liệu
            this.list.clear();
            return false;      // Trả về false để Controller báo lỗi
        }
    }

    @Override
    public boolean saveToFile() {
        try {
            empFile.save(list);
            this.saved = true;
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean add(Employee x) {
        if (getById(x.getId()) == null) {
            list.add(x);
            saved = false;
            return true;
        }
        return false;
    }

    @Override
    public Employee getById(String id) {
        for (Employee e : list) {
            if (e.getId().equalsIgnoreCase(id)) {
                return e;
            }
        }
        return null;
    }

    @Override
    public boolean remove(String id) {
        Employee e = getById(id);
        if (e != null) {
            list.remove(e);
            saved = false;
            return true;
        }
        return false;
    }

    public boolean update(String id, String newName, Role newRole, double newSalary, int newDays, double newBonus, String newStatus) {
        Employee emp = getById(id);
        // Kiểm tra an toàn: Nếu không tìm thấy nhân viên để sửa thì thoát
        if (emp == null) {
            return false;
        }        
        emp.setName(newName);
        emp.setRole(newRole);
        emp.setBaseSalary(newSalary);
        emp.setWorkingDays(newDays);
        emp.setBonus(newBonus);
        emp.setStatus(newStatus);       
        this.saved = false;       
        return true;
    }

    public List<Employee> searchByAttribute(String keyword) {
        List<Employee> result = new ArrayList<>();
        String lowerKey = keyword.toLowerCase();
        for (Employee e : list) {
            if (e.getId().toLowerCase().contains(lowerKey)
                    || e.getName().toLowerCase().contains(lowerKey)
                    || e.getRole().getLabel().toLowerCase().contains(lowerKey)
                    || e.getStatus().toLowerCase().contains(lowerKey)) {
                result.add(e);
            }
        }
        return result;
    }

    // Hàm này chỉ làm đúng nhiệm vụ nghiệp vụ: Lọc dữ liệu
    public List<Employee> getActiveEmployees() {
        List<Employee> activeList = new ArrayList<>();
        for (Employee e : list) {
            if ("active".equalsIgnoreCase(e.getStatus())) {
                activeList.add(e);
            }
        }
        return activeList;
    }
}
