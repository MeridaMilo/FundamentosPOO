/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.josecastañeda.model;

/**
 *
 * @author informatica
 */
public class Perro extends Animal{
    private boolean entrenado;
    public void traerPelota(){
System.out.println("El perro "+super.getNombre()+" Trae la pelota");
}
    //get y set
    
    public boolean getEntrenado(){
        retun this.entrenado;
        
    }
    public void setEntrenado(boolean entrenado){
        this.entrenado = entrenado;
    }
    
    
}
