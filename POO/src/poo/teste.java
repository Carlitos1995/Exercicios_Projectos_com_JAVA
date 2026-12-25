/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package poo;

/**
 *
 * @author hp
 */
public class teste {
    int raiz(int n){
        int raiz=0,impar=1;
        while(n >=impar){
         n-=impar;
         impar+=impar;
          ++raiz;
         }
        return raiz;
    }
}
