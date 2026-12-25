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
public class Venda {
    private int id_venda;
    private int id_pedido;
    private int id_forma_pagamento;
    private double valor;
    private Date data;

    public Venda(int id_venda, int id_pedido, int id_forma_pagamento, double valor, Date data) {
        this.id_venda = id_venda;
        this.id_pedido = id_pedido;
        this.id_forma_pagamento = id_forma_pagamento;
        this.valor = valor;
        this.data = data;
    }

    public int getId_venda() {
        return id_venda;
    }

    public void setId_venda(int id_venda) {
        this.id_venda = id_venda;
    }

    public int getId_pedido() {
        return id_pedido;
    }

    public void setId_pedido(int id_pedido) {
        this.id_pedido = id_pedido;
    }

    public int getId_forma_pagamento() {
        return id_forma_pagamento;
    }

    public void setId_forma_pagamento(int id_forma_pagamento) {
        this.id_forma_pagamento = id_forma_pagamento;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    
    
}
