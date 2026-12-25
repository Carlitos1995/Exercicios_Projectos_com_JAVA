/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package testmmmm;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

/**
 *
 * @author hp
 */
public class TestMMMM {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException, IOException {
        // TODO code application logic here
        // ESCREVER NO FICHEIRO
        String [] faculdadeDEciencias = {"Ciencia Da Computacao","Engenharia Geografia","Fisica","Geofisica","Geologia","Matematica","Meteorologia","Quimica"};
        FileOutputStream f = new FileOutputStream ("C:\\Users\\hp\\Documents\\NetBeansProjects\\P-POO\\src\\Ficheiros\\Faculdade\\FcienciaFF.txt");
        ObjectOutputStream esqO = new ObjectOutputStream(f);
        
        esqO.writeObject(faculdadeDEciencias);
        esqO.close();
    }
    
}
