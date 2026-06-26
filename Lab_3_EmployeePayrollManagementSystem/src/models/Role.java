/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package models;

/**
 *
 * @author Minh
 */
public enum Role {
    // 1. Định nghĩa các hằng số với cặp (ID, Nhãn)
    DEVELOPER(1, "Developer"),
    TESTER(2, "Tester"),
    MANAGER(3, "Manager"),
    HR(4, "HR");

    private final int id;
    private final String label;

    // Constructor
    Role(int id, String label) {
        this.id = id;
        this.label = label;
    }

    public int getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    /**
     * Hàm cải tiến: Nhận diện cả số (1, 2...) lẫn chữ (Developer, Tester...)
     */
    public static Role fromString(String input) {
        if (input == null) return null;
        input = input.trim();
        for (Role r : Role.values()) {
            // Kiểm tra nếu người dùng nhập số (ví dụ "1")
            if (String.valueOf(r.id).equals(input)) {
                return r;
            }
            // Kiểm tra nếu người dùng nhập chữ (ví dụ "Developer")
            if (r.label.equalsIgnoreCase(input)) {
                return r;
            }
        }
        return null; // Không khớp cái nào thì trả về null
    }
}