/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package finalPolimorfismo;

import polimorfismoteste.*;

/**
 *
 * @author hp
 */
public class PolimorfismoTeste {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Animal Ani = new Animal();
        Animal cao = new Cao();
        Animal gato = new Gato();
        Ani.emitirSom();
        cao.emitirSom();
        gato.emitirSom();
    }
    
}
