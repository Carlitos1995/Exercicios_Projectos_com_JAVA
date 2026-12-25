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
public class Funcionario {
    private String nome;
    
    public String getNome(){
        return this.nome; 
    }
    
    public void setNome(String n){
        this.nome=n;
    }

    @Override
    public String toString() {
        return "Funcionario{" + "nome=" + nome + '}';
    }
}
