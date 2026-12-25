/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

/**
 *
 * @author HP
 */
public class Cliente {
    private int id_cliente;
    private String nome;
    private String email;
    private String password;
    private int telefone;
    private String endereco;

    public Cliente() {
    }
   
    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getTelefone() {
        return telefone;
    }

    public void setTelefone(int telefone) {
        this.telefone = telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    @Override
    public String toString() {
        return "Cliente{" + "nome=" + nome + ", email=" + email + ", password=" + password +", telefone=" + telefone + ", endereco=" + endereco +'}';
    }

    public Cliente(int id_cliente, String nome, String email, String password, int telefone, String endereco) {
        this.id_cliente = id_cliente;
        this.nome = nome;
        this.email = email;
        this.password = password;
        this.telefone = telefone;
        this.endereco = endereco;
    }
    
    
    
    
    
}
