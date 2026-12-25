/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package importaraquivo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

/**
 *
 * @author N
 */
public class ImportarAquivo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
        String NomeArquivo = "C:\\Users\\N\\Desktop\\F.P.P\\Burrinho Gv2__]#17\\equipas.txt";
        String linha = "";
        Scanner A = new Scanner (System.in);
        //Pegando o Arquivo
        System.out.println("Insira o nome do Arquivo:");
        NomeArquivo = A.nextLine();
        //Abrindo o Arquivo
        File arq  = new File(NomeArquivo);
        //Arquivo existe
        if(arq.exists()){
        //Tentando ler arquivo
            try{
               //Abrindo o Arquivo  para leitura
                FileReader reader = new FileReader(NomeArquivo);
                //Leitor do Arquivo
                BufferedReader leitor = new BufferedReader (reader);
                while(true){
                    linha = leitor.readLine();
                    if(linha == null)
                        break;
                    System.out.println(linha);
                }
              }catch(Exception erro){}
        }
         //Se nao Existir
        else
            System.out.println("Arquivo nao Existe!");
        
        
    }
    
}
