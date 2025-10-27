/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eserciziomain3;
import java.util.ArrayList;
/**
 *
 * @author ruben
 */
public class Squadra {
    
    private String nome,città;
    ArrayList<Giocatore> squad=new ArrayList<Giocatore>();
    
    public Squadra(String n,String c){
        this.nome=n;
        this.città=c;
    }
    
    public void aggiungiGiocatore(Giocatore g){
        squad.add(g);
    }
    public void rimuoviGiocatore(Giocatore g){
        squad.remove(g);
    }
    
    public ArrayList<Giocatore> getGiocatori(){
        return squad;
    }
    
    @Override
    public String toString(){
        return "la squadra e "+nome+" e la citta di provenienza e "+città;
    }
}
