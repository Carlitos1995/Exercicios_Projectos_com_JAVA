/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package factorial;

import java.util.Scanner;

/**
 *
 * @author N
 */
public class Factorial {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner A = new Scanner (System.in);
         int num, factorial;
         System.out.println("Digite o valor:");
         num = A.nextInt();
         if (num > 0){
             factorial = 1;
             for (int i = num; i> 0;i--){
                  factorial *= i;
                
            }
              System.out.println("O factorial "+num+"="+factorial);
         }else{
             System.out.println("Por favor intruduz um numero positivo");
         }
    }
    
}
