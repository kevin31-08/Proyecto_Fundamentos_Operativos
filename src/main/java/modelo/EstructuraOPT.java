/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class EstructuraOPT {
    private final ArrayList<Integer> marcos;
    private final ArrayList<Integer> referencias;
    private final int cantidadMarcos;
    private int indice;

    public EstructuraOPT(int cantidadMarcos, ArrayList<Integer> referencias) {
        this.marcos = new ArrayList<>(cantidadMarcos);
        this.referencias = new ArrayList<>(referencias);
        this.cantidadMarcos = cantidadMarcos;
        this.indice=-1;
    }
    
    public boolean insertarPagina(int numPagina){
        indice++;
        if (marcos.contains(numPagina)){
            return false;
        }
        if(marcos.size() >= cantidadMarcos){
            marcos.set(getMarcoVictima(indice), numPagina);
            return true;
        }
        marcos.add(numPagina);
        return true;
    }
    
    private int getMarcoVictima(int posicion){
        int mayorDistancia= -1;
        int marcoVictima = 0;
        
        for(int i = 0; i< cantidadMarcos; i++){
            int paginaCandidata = marcos.get(i);
            
            int siguienteUsoDeCandidato = referencias.subList(posicion+1, referencias.size()).indexOf(paginaCandidata);
            if(siguienteUsoDeCandidato == -1){
                return i;
            }
            if(siguienteUsoDeCandidato > mayorDistancia){
                mayorDistancia = siguienteUsoDeCandidato;
                marcoVictima = i;
            }
            
        }
        return marcoVictima;
    }

    public List<Integer> getMarcos() {
        return List.copyOf(marcos);
    } 
}
