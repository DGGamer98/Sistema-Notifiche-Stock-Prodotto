/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.sistemanotifichestockprodotto;

/**
 *
 * @author david
 */
public class SistemaNotificheStockProdotto {

    public static void main(String[] args) {
        System.out.println("Hello World!");

        Prodotto prodotto = new Prodotto("Play 5", 0);
        prodotto.setStock(5);
        prodotto.getStock();
        
        //Registro 2 Observer
        NegozioFisico store = new NegozioFisico("ODS store");
        UtenteRegistrato utente = new UtenteRegistrato("Davide");

        prodotto.register(store);
        prodotto.register(utente);
    
        prodotto.unregister(store);

    
        prodotto.notifica("Prodotto aggiornato");

    }
}
