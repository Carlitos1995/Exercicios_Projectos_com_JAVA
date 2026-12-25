/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author hp
 */
public class Exceptions {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner A = new Scanner(System.in);
        int a=0,b=0;
        try{
        System.out.println("Numero:");
        a = A.nextInt();
        System.out.println("Divisor:");
        b = A.nextInt();
        System.out.println(a/b);
        }catch(InputMismatchException e1){
            System.out.println("Erro de InputMismatchException");
        }
        catch(ArithmeticException e1){
            System.out.println("Erro de ArithmeticException");
        }
        
    }
    
}
