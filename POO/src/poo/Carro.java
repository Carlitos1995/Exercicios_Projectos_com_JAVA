/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package poo;

/**
 *
 * @author hp
 */
public class Carro {
    String modelo;
    int velocidadeMaxica;
    double segundoZeroCem;
    Motor motor;
    
    public Carro(){
        
    }
    
     public Carro( String modelo,int velocidadeMaxica,  double segundoZeroCem){
         this.modelo=modelo;
         this.velocidadeMaxica=velocidadeMaxica;
         this.segundoZeroCem=segundoZeroCem;
        
    }

    @Override
    public String toString() {
        return "Carro{" + "modelo=" + modelo + ", velocidadeMaxica=" + velocidadeMaxica + ", segundoZeroCem=" + segundoZeroCem + '}';
    }
}
