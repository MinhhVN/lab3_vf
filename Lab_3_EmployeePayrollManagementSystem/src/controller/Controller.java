/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import business.EmployeeManager;
import java.util.List;
import models.Employee;
import models.Role;
import tools.Acceptable;
import tools.Inputter;
import views.Menu;

/**
 *
 * @author Minh
 */
public class Controller {

    private Menu menu;
    private EmployeeManager empManager;
    private Inputter input;

    public Controller() {
        menu = new Menu();
        empManager = new EmployeeManager();
        input = new Inputter();

    }

    public void start() {
        try {
            empManager.readFromFile();
        } catch (Exception e) {
            // Chỉ in thông báo nếu thực sự có lỗi nghiêm trọng xảy ra
            System.out.println("Load data failed on startup!");
        }
        int choice;
        do {
            menu.displayMenu();
            // Lấy lựa chọn từ 1-9
            choice = input.getInt("Please choose an option (1-9): ", "Just 1-9!", "Invalid number!", 1, 9);
            switch (choice) {
                case 1:
                    loadData();
                    break;
                case 2:
                    addEmployee();
                    break;
                case 3:
                    updateEmployee();
                    break;
                case 4:
                    removeEmployee();
                    break;
                case 5:
                    searchEmployee();
                    break;
                case 6:
                    calculatePayroll();
                    break;
                case 7:
                    displayAll();
                    break;
                case 8:
                    saveData();
                    break;
                case 9:
                    quitProgram();
                    break;
            }
        } while (choice != 9);
    }

    private void loadData() {
        if (empManager.readFromFile()) {
            menu.displayMessenger("Data loaded successfully!");
        } else {
            menu.displayMessenger("Load data failed! Please check your file.");
        }
    }

    private void addEmployee() {
        System.out.println("--- Add New Employee ---");
        String id = input.getString("Enter Employee ID (E + 3 digits): ", "Invalid Format! Must be E001, E002...", Acceptable.EMP_ID).toUpperCase();
        if (empManager.getById(id) != null) {
            menu.displayMessenger("This Employee ID already exists!");
            return;
        }
        String name = input.getString("Enter Name: ", "Name cannot be empty or contain special chars!", Acceptable.NOT_EMPTY);
        String roleStr = input.getString("Enter Role (Developer, Tester, Manager, HR): ", "Invalid role!", Acceptable.ROLE_VALID);
        Role role = Role.fromString(roleStr);
        double salary = input.getDouble("Enter Base Salary (>0): ", "Salary must be > 0!", "Invalid number!", 0.1, Double.MAX_VALUE);
        int days = input.getInt("Enter Working Days (0-26): ", "Working days must be 0-26!", "Invalid number!", 0, 26);
        double bonus = input.getDouble("Enter Bonus (>=0): ", "Bonus cannot be negative!", "Invalid number!", 0, Double.MAX_VALUE);
        String status = input.getString("Enter Status (active/inactive): ", "Must be active or inactive!", Acceptable.STATUS_VALID);

        Employee e = new Employee(id, name, role, salary, days, bonus, status);
        if (empManager.add(e)) {
            menu.displayMessenger("Employee added successfully!");
        }
    }

    private void updateEmployee() {
        String id = input.getString("Enter Employee ID to update: ", "Invalid Format!", Acceptable.EMP_ID).toUpperCase();
        // Tìm kiếm nhân viên trong danh sách
        Employee e = empManager.getById(id);
        if (e == null) {
            menu.displayMessenger("This employee does not exist!");
            return;
        }
        // Hiển thị thông tin trước khi sửa
        menu.displayMessenger("Before update: " + e.toString());
        menu.displayMessenger("--- Leave blank if you don't want to change ---");

        String newName = input.getStringUpdate("New Name [" + e.getName() + "]: ", "Cannot be empty", Acceptable.NOT_EMPTY, e.getName());
        String roleStr = input.getStringUpdate("New Role (Developer,Tester,Manager,HR) [" + e.getRole().getLabel() + "]: ", "Invalid role", Acceptable.ROLE_VALID, e.getRole().getLabel());
        Role newRole = Role.fromString(roleStr);
        double newSalary = input.getDoubleUpdate("New Base Salary [" + e.getBaseSalary() + "]: ", "Must be positive", "Invalid number", 0.1, Double.MAX_VALUE, e.getBaseSalary());
        int newDays = input.getIntUpdate("New Working Days (0-26) [" + e.getWorkingDays() + "]: ", "Range 0-26", "Invalid number", 0, 26, e.getWorkingDays());
        double newBonus = input.getDoubleUpdate("New Bonus [" + e.getBonus() + "]: ", "Must be >= 0", "Invalid number", 0, Double.MAX_VALUE, e.getBonus());
        String newStatus = input.getStringUpdate("New Status (active/inactive) [" + e.getStatus() + "]: ", "Invalid status", Acceptable.STATUS_VALID, e.getStatus());

        if (empManager.update(id, newName, newRole, newSalary, newDays, newBonus, newStatus)) {
            menu.displayMessenger("Update employee successfully!");
            menu.displayMessenger("After update: " + e.toString());
        } else {
            menu.displayMessenger("Update failed!");
        }
    }

    private void removeEmployee() {
        System.out.println("--- Remove Employee ---");
        String id = input.getString("Enter Employee ID to remove: ", "Invalid format!", Acceptable.EMP_ID).toUpperCase();
        if (empManager.getById(id) == null) {
            menu.displayMessenger("Employee not found!");
            return;
        }
        if (menu.confirmYesNo("Are you sure you want to remove this employee? (Y/N): ")) {
            empManager.remove(id);
            menu.displayMessenger("Employee removed successfully!");
        }
    }

    private void searchEmployee() {
        System.out.println("--- Search Employee ---");
        String keyword = input.getString("Enter Keyword (ID, Name, Role, or Status): ", "Cannot be empty!", Acceptable.NOT_EMPTY);
        List<Employee> result = empManager.searchByAttribute(keyword);
        menu.displayEmployeeTable(result);
    }

    private void calculatePayroll() {
        System.out.println("--- Monthly Payroll ---");
        List<Employee> activeList = empManager.getActiveEmployees();
        menu.displayPayrollTable(activeList);
    }

    private void displayAll() {
        List<Employee> allEmployees = empManager.getAll();
        System.out.println("--- Employee List ---");
        menu.displayEmployeeTable(allEmployees);
    }

    private void saveData() {
        if (empManager.saveToFile()) {
            menu.displayMessenger("Data saved to employees.txt successfully!");
        } else {
            menu.displayMessenger("Save failed! Please check file permissions.");
        }
    }

    private void quitProgram() {
        if (!empManager.isSaved()) {
            if (menu.confirmYesNo("You have unsaved changes. Do you want to save before quitting? (Y/N): ")) {
                empManager.saveToFile();
                menu.displayMessenger("Data saved.");
            }
        }
        menu.displayMessenger("Exiting system. Goodbye!");
        System.exit(0);
    }
}
