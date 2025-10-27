/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eserciziomain3;

/**
 *
 * @author ruben
 */
public class EsercizioMain3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creo giocatori (possono esistere senza squadra)
        Giocatore g1 = new Giocatore("Marco Rossi", "Attaccante", 9);
        Giocatore g2 = new Giocatore("Luca Bianchi", "Portiere", 1);
        Giocatore g3 = new Giocatore("Andrea Verdi", "Difensore", 5);

        // Creo una squadra
        Squadra squadra = new Squadra("Tigers", "Milano");

        // Aggiungo giocatori alla squadra
        squadra.aggiungiGiocatore(g1);
        squadra.aggiungiGiocatore(g2);

        // Stampo lo stato
        System.out.println(squadra);
        for (Giocatore g : squadra.getGiocatori()) {
            System.out.println(" - " + g);
        }

        // Un giocatore può esistere anche senza squadra
        System.out.println("Giocatore indipendente: " + g3);

        // Rimuovo un giocatore
        squadra.rimuoviGiocatore(g2);

        System.out.println("Dopo la rimozione:");
        System.out.println(squadra);
        for (Giocatore g : squadra.getGiocatori()) {
            System.out.println(" - " + g);
        }
    }
    
}