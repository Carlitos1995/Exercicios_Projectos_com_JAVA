/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package t;


import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;



/**
 *
 * @author hp
 */
public class T {

    /**
     * @param args the command line arguments
     */
    /*
     private ArrayList<Candidato> ListaCandidatos; 
    
    public static void EscreverFc(Candidato c) throws FileNotFoundException, IOException {
        // ESCREVER NO FICHEIRO
        
        FileOutputStream f = new FileOutputStream ("C:\\Users\\hp\\Documents\\NetBeansProjects\\26POO\\P-POO\\src\\Ficheiros\\candidatos.txt");
        ObjectOutputStream esqO = new ObjectOutputStream(f);
        
        esqO.writeObject(c);
        
        esqO.close();
    }
    
     public static void lerFc() throws FileNotFoundException, IOException, ClassNotFoundException{
         
        FileInputStream f1 = new FileInputStream("C:\\Users\\hp\\Documents\\NetBeansProjects\\26POO\\P-POO\\src\\Ficheiros\\candidatos.txt");
        ObjectInputStream ob = new ObjectInputStream(f1);
        
        ArrayList<Object> OB= new ArrayList<>();
        OB.add(ob.readObject());
        System.out.println(OB);
        
        
        /*
        String[] nome1 = (String[]) ob.readObject();
        ob.close();
        
        System.out.println(Arrays.toString(nome1));
        */
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        
        
        
    }
    
}
