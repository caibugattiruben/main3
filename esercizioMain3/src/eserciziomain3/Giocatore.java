/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eserciziomain3;

/**
 *
 * @author ruben
 */
public class Giocatore {
    
    private String nome,posizione;
    private int numero;
    
    public Giocatore(String n,String pos,int num){
        this.nome=n;
        this.posizione=pos;
        this.numero=num;
    }
    
    @Override
    public String toString(){
        return "il nome del giocatore e "+nome+" e la posizione del giocatore e "+posizione+" e il suo numero e "+numero;
    }
}
