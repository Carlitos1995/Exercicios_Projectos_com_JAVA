
import java.util.Scanner;


public class AUT {
    int CONT;
    char palavra [];
    public static void main(String args []){
        AUT AUTOMATO = new AUT();
        String SENTENCA;
        Scanner A = new Scanner(System.in);
        System.out.println("Entre com a sentença:");
        SENTENCA= A.nextLine();
        AUTOMATO.palavra=SENTENCA.toCharArray();
        AUTOMATO.Iniciar();
   
    }
    public void Iniciar(){
        CONT=0;
        q0();
    }
    public void q0(){
        if(CONT<palavra.length){
              if(palavra[CONT] == 'a'){
                  CONT++;
                  q1();   
              }
              else if(palavra[CONT] == 'c'){ 
                  qf();   
              }
              else{
                  qerro();
              }
        }
         else{
                  qerro();
              }
    }
    public void q1(){
       if(CONT<palavra.length){
              if(palavra[CONT] == 'b'){
                  CONT++;
                  q2();   
              }
              else{
                  qerro();
              }
        }
        else{
           qerro();
        }
    
    }
    public void q2(){
         if(CONT<palavra.length){
              if(palavra[CONT] == 'b'){
                  CONT++;
                  q0();    
              }
              else{
                  qerro();
              }
        }
         else{
              qerro();
         }
    
    }
    public void qf(){
        System.err.println("PALAVRA ACEITA PELO O AUTOMATO");
    }
    public void qerro(){
        System.err.println("PALAVRA NAO ACEITA PELO O AUTOMATO");
    }
    
    
}
