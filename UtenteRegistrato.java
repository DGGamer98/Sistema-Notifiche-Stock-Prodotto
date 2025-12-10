/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemanotifichestockprodotto;

/**
 *
 * @author david
 */
public class UtenteRegistrato implements Observer {

    private String nome;

    public UtenteRegistrato(String nome) {
        this.nome = nome;
    }

    @Override
    public void update(int nuovoStock) {
        System.out.println(nome + " lo stock  stato cambiato " + nuovoStock);
    }

    @Override
    public String toString() {
        return "Cliente1{" + "nome=" + nome + '}';
    }

}
