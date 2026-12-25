
package teste_turing;

import java.util.Scanner;

/**
 *
 * @author Carlos Augusto Neto
 */
public class Teste_Turing {
    int cont;
    char FITA [];
    public static void main(String[] args) {
        Teste_Turing  MAQ = new Teste_Turing ();
        Scanner A = new Scanner(System.in);
        String PALAVRA;
        PALAVRA = A.nextLine();
        MAQ.iniciar(PALAVRA);
    }
    
    public void iniciar(String SETENCA){
        cont = 0;
        FITA =SETENCA.toCharArray();
        q0();
    }
    
    public void q0(){
       if (cont < FITA.length){
           if(FITA[cont]=='T'){
               FITA[cont]='T';
               cont++;
               q4();
           }
           else if (FITA[cont]=='B'){
               FITA[cont]='B';
               cont++;
               q3();
           }
           else if (FITA[cont]=='a'){
               FITA[cont]='A';
               cont++;
               q1();
           }
           else{
               qerro();
           }
           
       }
    }
    public void q1 (){
    if (cont < FITA.length){
           if(FITA[cont]=='a'){
               FITA[cont]='a';
               cont++;
               q1();
           }
           else if (FITA[cont]=='B'){
               FITA[cont]='B';
               cont++;
               q1();
           }
           else if (FITA[cont]=='b'){
               FITA[cont]='B';
               cont--;
               q2();
           }
           else{
               qerro();
           }
           
       }
    }
    }
    public void q2(){
  

    }


    public void q3(){}
    public void q4(){}
    public void qerr(){}
    
}
