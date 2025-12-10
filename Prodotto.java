/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemanotifichestockprodotto;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author david
 */
public class Prodotto implements Subject {

    private String nome;
    private int stock;
    private List<Observer> prodotti;

    public Prodotto(String nome, int stock) {
        this.nome = nome;
        this.stock = stock;
        this.prodotti = new ArrayList();
    }

    public void setStock(int s) {
        if (s > 0) {
            this.stock = s;
            notifyObservers();
        } else {
            System.out.println("Lo stocks è minore");
        }
    }

    public int getStock() {
        return stock;
    }

    @Override
    public void register(Observer o) {
        prodotti.add(o);
        System.out.println("Il prodotto aggiunto con successo");
    }

    @Override
    public void unregister(Observer o) {
        prodotti.remove(o);
        System.out.println("Il prodotto è stato rimosso");
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : prodotti) {
            observer.update(stock);
        }
    }

    public void notifica(String t) {
        System.out.println(stock + "" + t);
        notifyObservers();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
