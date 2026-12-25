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
public class CarroTeste {
    
    public static void main (String [] args){
      Carro ferrari = new Carro();
      ferrari.modelo="Ferrari Enzo";
      ferrari.segundoZeroCem=349;
      ferrari.velocidadeMaxica=3;
      
      Carro i10 = new Carro("I10Dois",1222,3);
        System.out.println(i10.modelo);
    }
    
}
