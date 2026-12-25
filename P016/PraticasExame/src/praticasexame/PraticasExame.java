/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package praticasexame;

/**
 *
 * @author N
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class PraticasExame {
static Scanner ler = new Scanner(System.in);
    /**
     * @param args the command line arguments
     */

    //METODO QUE RETORNA A SOMA DE TODOS OS NUMEROS.
    /*
    public static int somatorio(int v[],int q){
      int soma = 0;
      for(int i  = 0;i<q;i++){
          soma +=v[i];
      }
      return soma;
     }
    */

    /*
    //METODO QUE RETORNA A MAIOR NUMERO DE TODOS OS NUMEROS.
    public static int VariosMaior(int v[],int q){
     int maior = v[0];
      for(int i  = 0;i<q;i++){
         if(v[i]>maior)
         maior = v[i];
      }
      return maior;
    
    }
    */
    
    public static void main(String[] args) throws IOException {
        // TODO code application logic here
        /*
        //Programa que recebe um conjunto de numeros do utilizador e mostre a soma de todos apartir do retorno do metodo somatorio 
        Scanner A = new Scanner (System.in);
        int quant,i;
        System.out.println("Digite a quantidade:");
        quant = A.nextInt();
        int v[] = new int [quant];
        for( i = 0;i<quant;i++){
         v[i] = A.nextInt();
        }
        int r = somatorio(v,quant);
        System.out.println("O somatorio e ="+r);
        */
        
        /*
        //OPERADOR TERNARIO
        int n1 = 0 ,n2 = 0,res;
        System.out.println("Digite n1:");
        n1 = ler.nextInt();
        System.out.println("Digite n2:");
        n2 = ler.nextInt();
        res = ( n1 > n2) ? n1 : n2;
        System.out.println(res);
        */
        
        /*
        //APRESENTAR TODOS OS NUMEROS IMPARES DE M e N onde M<N
        int M ,N;
        System.out.println("Valor de M:");
        M = ler.nextInt();
        System.out.println("Valor de N:");
        N = ler.nextInt();
        if(M<N){
        for(int i =M+1;i<N;i++){
            if(i % 2 != 0){
                System.out.println(i);
            }
        }
        }
        */
        
        /*
        //Programa que recebe um conjunto de numeros do utilizador  retorna o maior.
        Scanner A = new Scanner (System.in);
        int quant,i;
        System.out.println("Digite a quantidade:");
        quant = A.nextInt();
        int v[] = new int [quant];
        for( i = 0;i<quant;i++){
         v[i] = A.nextInt();
        }
        int r = VariosMaior(v,quant);
        System.out.println("O maior o numero ="+r);
        */
      
        //Ex estras: Maior com o for,MultiplicacaoDeMatriz,MediaAcimaDaTurma,Primo
        
        
        /*
        //Manipulacao com os ArrayList
        ArrayList <String> lista = new ArrayList <>();
        lista.add("carlos");
        lista.add("Luzia");
        lista.add("Nelson");
        lista.add("Vina");
        lista.add(1,"Ariclene");
        System.out.println(lista);
        System.out.println(lista.size());
        System.out.println(lista.get(0));
        System.out.println(lista.indexOf("carlos"));
        lista.remove("Vina");
        System.out.println(lista);
        System.out.println(lista.contains("Luzia"));
        Collections.sort(lista);
        System.out.println(lista);
        */
        
        /*
        //GRAVACAO DE ELEMENTOS PARA O ARQUIVO QUE EU CRIEI
        Writer bb = new FileWriter("C:\\Users\\Public\\Documents\\F.P(JAVA)\\Pratica\\teste.txt");
        try{
        BufferedWriter conexao = new BufferedWriter(bb);
        conexao.write("Isto e um teste de escrita no arquivo");
        conexao.write("Carlos");
        conexao.write("Sara");
        conexao.write("Irina");
        conexao.close();
        }catch(Exception e){
            System.out.println("Erro durante a maipulacao do Arquivo");
        }
        */
      
        /*
        //LER TODOS ELEMENTOS DO ARQUIVO QUE EU CRIEI
        String linha;
        Reader bb = new FileReader("C:\\\\Users\\\\Public\\\\Documents\\\\F.P(JAVA)\\\\Pratica\\\\pais.txt");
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
        */
        
       
        
       }
    
}
