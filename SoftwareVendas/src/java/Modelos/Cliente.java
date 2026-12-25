/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelos;

/**
 *
 * @author Carlos Augusto Neto
 */
public class Cliente {
     int id_cliente;
     String nome;
     int telefone;
     int n_cartao_credito;
     String email,morada, comentario_livro;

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

    public int getTelefone() {
        return telefone;
    }

    public void setTelefone(int telefone) {
        this.telefone = telefone;
    }

    public int getN_cartao_credito() {
        return n_cartao_credito;
    }

    public void setN_cartao_credito(int n_cartao_credito) {
        this.n_cartao_credito = n_cartao_credito;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMorada() {
        return morada;
    }

    public void setMorada(String morada) {
        this.morada = morada;
    }

    public String getComentario_livro() {
        return comentario_livro;
    }

    public void setComentario_livro(String comentario_livro) {
        this.comentario_livro = comentario_livro;
    }
       
}
