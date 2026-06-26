/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package business;

import java.util.List;

/**
 *
 * @author Minh
 */
public interface IManager<T> {

    List<T> getAll();

    boolean isSaved();

    void setSaved(boolean saved);

    boolean add(T x);

    T getById(String id);

    boolean remove(String id);

    boolean saveToFile();

    boolean readFromFile();
}
