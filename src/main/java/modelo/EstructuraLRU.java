/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Arrays;
import java.util.LinkedHashMap;

/**
 *
 * @author User
 */
public class EstructuraLRU {
    private final LinkedHashMap<Integer, Integer> listaLRU;
    private final int[] marcos;
    private final int cantidadMarcos;
    private int contadorAciertos = 0;
    private int contadorFallos = 0;

    public EstructuraLRU(int cantidadMarcos) {
        this.listaLRU = new LinkedHashMap<>(cantidadMarcos, 0.75f, true);
        this.marcos = new int[cantidadMarcos];
        this.cantidadMarcos = cantidadMarcos;
    }
    /*
    
    
    */
    public boolean insertarPagina(int numPagina) {
        
        if (listaLRU.get(numPagina) != null) {
            contadorAciertos++;
            return false;
        }
        
        int marco = listaLRU.size(); 
        
        if (listaLRU.size() >= cantidadMarcos){
            int victima = listaLRU.keySet().iterator().next();
            marco = listaLRU.remove(victima);
        }
        
        listaLRU.put(numPagina, marco);
        marcos[marco] = numPagina;
        contadorFallos++;
        return true;
    }
    public int[] getMarcos(){
        return Arrays.copyOf(marcos, listaLRU.size());
    }
    public int getContadorAciertos() {
        return contadorAciertos;
    }
    public int getContadorFallos() {
        return contadorFallos;
    }
}
