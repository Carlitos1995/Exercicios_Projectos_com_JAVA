/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projectocalculadora;

import java.rmi.Naming;

/**
 *
 * @author Carlos Augusto Neto
 */
public class CalculadoraClient {
    public static void main(String[] args){
        try{
            Calculadora c = (Calculadora) Naming.lookup("rmi://192.168.86.10:1099/CalculadoraService");
            System.out.println("Adiçao:"+c.add(10, 15));
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
