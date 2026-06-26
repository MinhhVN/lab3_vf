/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Minh
 */
public class Employee {

    private String id;
    private String name;
    private Role role;
    private double baseSalary;
    private int workingDays;
    private double bonus;
    private String status;
    // Constructor đầy đủ: Dùng khi load dữ liệu từ file lên
    public Employee(String id, String name, Role role, double baseSalary, int workingDays, double bonus, String status) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.baseSalary = baseSalary;
        this.workingDays = workingDays;
        this.bonus = bonus;
        this.status = status.toLowerCase();
    }
    // Constructor không có status: Dùng khi thêm mới nhân viên từ bàn phím    
    public Employee(String id, String name, Role role, double baseSalary, int workingDays, double bonus) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.baseSalary = baseSalary;
        this.workingDays = workingDays;
        this.bonus = bonus;
        this.status = "active";
    }

    public double calSalary() {
        if (this.status.equalsIgnoreCase("active")) {
            return (this.baseSalary / 26.0) * this.workingDays + this.bonus;
        }
        return 0; // Inactive employees get 0
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public int getWorkingDays() {
        return workingDays;
    }

    public void setWorkingDays(int workingDays) {
        this.workingDays = workingDays;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status != null) {
            this.status = status.toLowerCase();
        }
    }

    @Override
    public String toString() {
        return id + ", " + name + ", " + role.getLabel() + ", " + baseSalary + ", " + workingDays + ", " + bonus + ", " + status;
    }
}
