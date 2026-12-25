/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import java.sql.Date;

/**
 *
 * @author HP
 */
public class Pedido {
    private int id_pedido;
    private int id_cliente;
    private int id_produto;
    private int quantidade;
    private Date data_venda;

    public Pedido(int id_pedido, int id_cliente, int id_produto, int quantidade, Date data_venda) {
        this.id_pedido = id_pedido;
        this.id_cliente = id_cliente;
        this.id_produto = id_produto;
        this.quantidade = quantidade;
        this.data_venda = data_venda;
    }

    public int getId_pedido() {
        return id_pedido;
    }

    public void setId_pedido(int id_pedido) {
        this.id_pedido = id_pedido;
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public int getId_produto() {
        return id_produto;
    }

    public void setId_produto(int id_produto) {
        this.id_produto = id_produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Date getData_venda() {
        return data_venda;
    }

    public void setData_venda(Date data_venda) {
        this.data_venda = data_venda;
    }
    
    
    
}
