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
public class POO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        /*
        Cachorro c = new Cachorro();
        c.raca="Caniche";
        c.tamanho=40;
        c.latir();
        
        teste t = new teste();
        int r =t.raiz(25);
        System.out.println(r);
        
        Funcionario f = new Funcionario();
        f.setNome("Carlinhos");
        f.getNome();
        System.out.println(""+f.toString());
        */
        Carro ferrari = new Carro();
        ferrari.modelo="Ferrari Enzo";
        ferrari.segundoZeroCem=349;
        ferrari.velocidadeMaxica=3;
        
        Motor v12= new Motor();
        v12.potencia="v12";
        v12.tipo=4433;
        ferrari.motor=v12;//adiciona motor ao carro
      
        Carro i10 = new Carro("I10Dois",1222,3);
        Motor v7= new Motor("V7",3332);
        i10.motor= v7;
        
        System.out.println(ferrari.motor.potencia);
        System.out.println(i10.modelo);
        
        System.out.println(ferrari.toString());
        
    }
    
}
