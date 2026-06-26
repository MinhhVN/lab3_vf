/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package tools;

/**
 *
 * @author Minh
 */
public interface Acceptable {
    String EMP_ID = "^(?i)E\\d{3}$";
    String ROLE_VALID = "^(?i)(Developer|Tester|Manager|HR|[1-4])$";
    String STATUS_VALID = "^(?i)(active|inactive)$";
    String NOT_EMPTY = "^(?!\\s*$).+";
}
