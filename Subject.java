/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.sistemanotifichestockprodotto;


/**
 *
 * @author david
 */
public interface Subject {
    void register(Observer o);
    void unregister(Observer o);
    void notifyObservers();
}
