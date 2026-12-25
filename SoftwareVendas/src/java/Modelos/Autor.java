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
public class Autor {
     int id_autor;
     String nome;
     Date data_nasce;

    public int getId_autor() {
        return id_autor;
    }

    public void setId_autor(int id_autor) {
        this.id_autor = id_autor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Date getData_nasce() {
        return data_nasce;
    }

    public void setData_nasce(Date data_nasce) {
        this.data_nasce = data_nasce;
    }
     
     
}
