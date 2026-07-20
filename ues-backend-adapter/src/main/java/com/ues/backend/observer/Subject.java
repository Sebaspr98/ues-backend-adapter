/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ues.backend.observer;

import com.ues.backend.observer.Observer;

/**
 *
 * @author sebas
 */
public interface Subject {

    void agregarObserver(Observer observer);

    void eliminarObserver(Observer observer);

    void notificarObservers(String mensaje);
    
}
