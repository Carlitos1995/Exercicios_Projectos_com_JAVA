/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projectoautomato;


import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author GILBERTO FERREIRA
 */
public class ProjectoAutomato {

    
    public int cont=0 ;
    public String palavra ;
    public String entrada;
    public String saida;
    public String seta;      
    public String univers;
    List<String> Palavras;
    
     public void face(String seta,String Saida, String Entrada){
        System.out.println("Entrada: "+entrada);
        System.out.println("        "+seta);
        System.out.println("Saida: "+saida);
        System.out.println("      "+seta);
    }
    public void iniciar(){
        Palavras = new ArrayList<>();
        Collections.addAll(Palavras,"x","c","d","m","n","o","p");
        
      
    }

   public void q0(String z){
       
           entrada=z;
           saida="a";
           seta=" ^";
           face(seta, saida,entrada);       
    }
    public void q1(String Z){
           entrada=entrada+Z;
           saida=saida+"b";
           seta="  ^";
          face(seta, saida,entrada);
          
           
    }
    public void q2(String Z){
               entrada=Z;
               saida=saida+"c";
               seta="   ^";
                face(seta, saida,entrada);
              
  
    }
    public void q3(String Z){
               entrada=entrada+Z;
                saida=saida+"d";
                seta="    ^";
               face(seta, saida,entrada);
    }
    public void q4(String Z){
           if(Z=="R" ){
               entrada=entrada+"R";
                saida=saida+"r";
                seta="     ^";
                face(seta, saida,entrada);
               
            }else if(Z=="L"){
                entrada=entrada+"L";
                saida=saida+"l";
                seta="     ^";
                face(seta, saida,entrada);
                //setCont(getCont() + 1);
           
       }
    
    }
    public void q5(String Z){
               entrada=entrada+Z;
                saida=saida+"e";
                seta="      ^";
                face(seta, saida,entrada);
                
            
       }
        
        
    
  
    //............................
    public void q6(String Z){ 
               entrada=entrada+Z;
                saida=saida+"r";
                seta="      ^";
              face(seta, saida,entrada);  
    }
    public void q7(String Z){
        
               entrada=entrada+Z;
                saida=saida+"e";
                seta="       ^";
               face(seta, saida,entrada);
    }
    public void q8(){
        
    }
    public void q9(){
        
    }
    public void q10(){
        
    }
    public void qMensage(){
        System.out.println("Palavra Invalida");
    }
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
       ProjectoAutomato auto=new ProjectoAutomato();
        //String sentenca = null;
       // System.out.print("Digite a Sentença: ");
        //auto.palavra=sentenca.toCharArray();
        
        //System.out.println("\n-----------------------------------------------\n");
        //System.out.print("SENTENÇA: "+sentenca);
        //System.out.print("\n-----------------------------------------------\n\n");
        //auto.iniciar();
      
       // System.out.println(auto.Palavras);
        
    }

    /**
     * @return the cont
     */
    public int getCont() {
        return cont;
    }

    /**
     * @param cont the cont to set
     */
    public void setCont() {
        this.cont++;
    }

    /**
     * @return the palavra
     */
    public String getPalavra() {
        return palavra;
    }

    /**
     * @param palavra the palavra to set
     */
    public void setPalavra(String palavra) {
        this.palavra =this.palavra+palavra;
    }
    
}
