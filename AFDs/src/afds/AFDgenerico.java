
package afds;

import java.util.Scanner;


public class AFDgenerico {
static int [] aceitacao ={1};
//estados
//alfabeto= 0,1

static int[][] transicao ={{0,1},{1,0}};
static int estadoInicial=0;

    public static void main(String[] args) {
     String entrada = "";
     int estado =estadoInicial;
     int posicao=0;
        Scanner A = new Scanner(System.in);
     
        System.out.println("Digite valores:");
        entrada= A.nextLine();
        
     
     while(posicao < entrada.length()){
         imprimeCI(entrada,estado,posicao);
         char elemento = entrada.charAt(posicao);
         //System.out.println(posicao+":"+elemento);
        int elementoInt= Integer.parseInt(elemento+"");
        estado = transicao [estado][elementoInt];
         posicao++;
     
     }
     imprimeCI(entrada,estado,posicao);
     boolean aceita = false;
     for(int i: aceitacao){
         if(estado == i) aceita = true;
     }
     if(aceita){
         System.out.println("Aceita");
     }else{
         System.out.println("Nao Aceita");
     }
     
    }
    
    public static void imprimeCI(String entrada, int estado,int posicao){
        System.out.print(entrada.substring(0,posicao));
        System.out.print("[q"+estado+"]");
        System.out.println(entrada.substring(posicao));
    }
    
}
