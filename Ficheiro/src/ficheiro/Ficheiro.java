
package ficheiro;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Ficheiro {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
          //ESCREVER NO FICHEIRO
          /*
        FileWriter esc = new FileWriter("C:\\Users\\hp\\Documents\\NetBeansProjects\\PastaCOMFICHEIRO\\escrever.txt");
        BufferedWriter escreva = new  BufferedWriter(esc);
        try{
            escreva.write("Calili");
            escreva.write("Debola");
            escreva.write("Calise");
            escreva.write("Carlitos");
            escreva.write("Carlos");
            escreva.write("Ma....to");
            escreva.write("Calili");
            escreva.close();
        }catch(Exception e){
            System.out.println("Falha ao escrever");
        }
        */
        //LEITURA DO FICHEIRO
        FileReader ler = new FileReader("C:\\Users\\hp\\Documents\\NetBeansProjects\\PastaCOMFICHEIRO\\escrever.txt");
       
        try{
             BufferedReader L= new BufferedReader(ler);
             String con;
             con= L.readLine();
             while(con!= null){
                 System.out.println(con);
                 con= L.readLine();
             }
             L.close();
        }catch(Exception e){
             System.out.println("Falha ao ler");
        }
    }
    
}
