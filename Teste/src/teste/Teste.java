/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package teste;

import java.util.Scanner;

/**
 *
 * @author hp
 */
public class Teste {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner A = new Scanner (System.in);
        int n1 =0,n2=0;
        System.out.println("N1:");
        n1 = A.nextInt();
        System.out.println("N2:");
        n2 = A.nextInt();
        System.out.println("Soma"+soma(n1,n2));
        System.out.println("Divisao"+divisao(n1,n2));
        System.out.println("Multiplicacao"+Multiplicacao(n1,n2));
    }
    
    public static int soma (int num1, int num2){
        for(int i=0;i<num2;i++){
           num1++;
        }
        return num1;
    }
    
     public static int divisao (int num1, int num2){
         int i;
        for( i=0;num1>=num2;i++){
           num1 =num1-num2;
        }
        return i;
    }
     
    public static int Multiplicacao (int num1, int num2){
         int i;
        for( i=0;num1>num2;i++){
           num1 *=num1;
        }
        return i;
        
    }
    
       
}
