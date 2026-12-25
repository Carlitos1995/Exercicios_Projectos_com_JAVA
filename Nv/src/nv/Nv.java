/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package nv;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

/**
 *
 * @author hp
 */
public class Nv {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
    
     public static void escreverFicheiro() throws IOException{
        Writer w = new FileWriter("C:\\x\\geral.txt");
        BufferedWriter fE = new BufferedWriter(w);
        
        
        fE.write("Angola");
        fE.close();  
    }
     
     
     
     
    
}
