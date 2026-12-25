
package serializacaolfa;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;


public class SerializacaoLFA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        // TODO code application logic here
        escreverFicheiro();
        lerFicheiro();
    }
    
    public static void escreverFicheiro() throws IOException{
        Writer bb = new FileWriter("C:\\Users\\hp\\Documents\\NetBeansProjects\\LFA-P\\Ficheiro\\esc.txt");
        try{
        BufferedWriter conexao = new BufferedWriter(bb);
        conexao.write("0001");
        conexao.write("99999");
        conexao.write("12221");
        conexao.write("09090");
        conexao.close();
        }catch(Exception e){
            System.out.println("Erro durante a maipulacao do Arquivo");
        }
    }
    
    public static void lerFicheiro() throws FileNotFoundException{
          String linha;
        Reader bb = new FileReader("C:\\Users\\hp\\Documents\\NetBeansProjects\\LFA-P\\Ficheiro\\esc.txt");
        try{
        BufferedReader conexao = new BufferedReader(bb);
        while((linha = conexao.readLine()) != null){
            System.out.println(linha);
            linha = conexao.readLine();
        }
        conexao.close();
        }catch(Exception e){
             System.out.println("Erro durante a maipulacao do Arquivo");
        }
    }
    
    
    
}
