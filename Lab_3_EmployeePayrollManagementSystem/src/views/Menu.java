/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package views;

import java.text.DecimalFormat;
import java.util.List;
import models.Employee;
import tools.Inputter;

/**
 *
 * @author Minh
 */
public class Menu {

    public void displayMenu() {
        System.out.println("========== Employee Payroll Management System ==========");
        System.out.println("1. Load employee data from file");
        System.out.println("2. Add a new employee");
        System.out.println("3. Update employee information");
        System.out.println("4. Remove an employee by ID");
        System.out.println("5. Search employees by attribute");
        System.out.println("6. Calculate monthly payroll (Active only)");
        System.out.println("7. Display employee list");
        System.out.println("8. Save data to file");
        System.out.println("9. Quit program");
        System.out.println("========================================================");
    }

    public boolean confirmYesNo(String welcome) {
        Inputter input = new Inputter();
        String result = input.getString(welcome, "Just Y or N", "[YNyn]");
        return result.equalsIgnoreCase("Y");
    }

    public void displayMessenger(String messenger) {
        System.out.println(messenger);
    }

    public void displayEmployeeTable(List<Employee> listToShow) {
        if (listToShow == null || listToShow.isEmpty()) {
            System.out.println("No employees matches the search criteria!");
            return;
        }
        System.out.println("-------------------------------------------------------------------------------------------------------------------------");
        System.out.println("ID         | Name                      | Role            | Base Salary     | Work Days    | Bonus          | Status  ");
        System.out.println("-------------------------------------------------------------------------------------------------------------------------");

        // Định dạng số có dấu phẩy phân cách hàng nghìn
        DecimalFormat df = new DecimalFormat("#,###.##");
        for (Employee e : listToShow) {            
            // %-10s: Căn lề trái 10 ký tự, %-25s: Căn lề trái 25 ký tự...
            System.out.printf("%-10s | %-25s | %-15s | %-15s | %-12d | %-14s | %s\n",
                    e.getId(), e.getName(), e.getRole().getLabel(), df.format(e.getBaseSalary()), e.getWorkingDays(),
                    df.format(e.getBonus()), e.getStatus());
        }
        System.out.println("-------------------------------------------------------------------------------------------------------------------------");
    }

    public void displayPayrollTable(List<Employee> activeList) {
        if (activeList == null || activeList.isEmpty()) {
            System.out.println("No active employees found to calculate payroll.");
            return;
        }
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("ID         | Name                      | Role            | Total Payroll    ");
        System.out.println("--------------------------------------------------------------------------------");
        DecimalFormat df = new DecimalFormat("#,###.##");
        for (Employee e : activeList) {
            // Gọi hàm calSalary()đã viết trong lớp Employee
            double totalSalary = e.calSalary();
            System.out.printf("%-10s | %-25s | %-15s | %-15s\n",
                    e.getId(), e.getName(), e.getRole().getLabel(), df.format(totalSalary));
        }
        System.out.println("--------------------------------------------------------------------------------");
    }
}
