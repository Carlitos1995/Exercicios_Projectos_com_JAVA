/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelos;

import java.sql.Date;

/**
 *
 * @author Carlos Augusto Neto
 */
public class Encomenda {
    int id_encomenda, id_livro, id_cliente;
    Date data_encomenda;
    String estado_encomenda;

    public int getId_encomenda() {
        return id_encomenda;
    }

    public void setId_encomenda(int id_encomenda) {
        this.id_encomenda = id_encomenda;
    }

    public int getId_livro() {
        return id_livro;
    }

    public void setId_livro(int id_livro) {
        this.id_livro = id_livro;
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public Date getData_encomenda() {
        return data_encomenda;
    }

    public void setData_encomenda(Date data_encomenda) {
        this.data_encomenda = data_encomenda;
    }

    public String getEstado_encomenda() {
        return estado_encomenda;
    }

    public void setEstado_encomenda(String estado_encomenda) {
        this.estado_encomenda = estado_encomenda;
    }
    
    
}
