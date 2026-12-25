/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package wsoap;

import java.io.Serializable;

/**
 *
 * @author oliveira
 */
public class Veiculo implements Serializable{
    private Integer codigo;
    private String placa;
    private Double capacidade;

    public Veiculo() {
    }

    public Veiculo(Integer codigo, String placa, Double capacidade) {
        this.codigo = codigo;
        this.placa = placa;
        this.capacidade = capacidade;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public Double getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(Double capacidade) {
        this.capacidade = capacidade;
    }
    
    
}
