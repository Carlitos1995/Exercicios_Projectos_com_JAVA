/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package polimorfismo;

/**
 *
 * @author hp
 */
public class Cachorro extends Animal{
    
    public Cachorro(){
      super(34,"carne");
    }
    
     void fazerBarulho(){
         System.out.println("AUa AUA");
     }
    
}
