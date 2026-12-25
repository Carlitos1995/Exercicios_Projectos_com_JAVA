
package afds;

import java.util.Scanner;


public class AFDs {
    
static int [] aceitacao ={1};
//estados
//alfabeto= 0,1

static int[][] transicao ={{0,1},{1,0}};
static int estadoInicial=0;

    public static void main(String[] args) {
     String entrada = "";
     int estado =0;
     int posicao=0;
        Scanner A = new Scanner(System.in);
     
        System.out.println("Digite valores:");
        entrada= A.nextLine();
        
     
     while(posicao < entrada.length()){
         imprimeCI(entrada,estado,posicao);
         char elemento = entrada.charAt(posicao);
         //System.out.println(posicao+":"+elemento);
         if(estado==0 && elemento== '0'){
             estado =0;
         }else if(estado==0 && elemento=='1'){
             estado =1;
         }else if(estado==1 && elemento=='0'){
             estado =1;
         }else if(estado==1 && elemento=='1'){
             estado =0;
         }
         posicao++;
     
     }
     imprimeCI(entrada,estado,posicao);
     
     if(estado== 1){
         System.out.println("Aceita");
     }else if(estado ==0){
         System.out.println("Nao Aceita");
     }
    }
    
    public static void imprimeCI(String entrada, int estado,int posicao){
        System.out.print(entrada.substring(0,posicao));
        System.out.print("[q"+estado+"]");
        System.out.println(entrada.substring(posicao));
    }
}
