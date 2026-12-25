/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pagamigo.Controler;

/**
 *
 * @author user
 */
public class PagAmigo {

    /**
     * @param args the command line arguments
     */
    private Integer codigoPagAmigo;
    private String banco;
    private String titular;
    private String numero_conta;
    private double saldo;
    
    
    /*public static void main(String[] args) {
        // TODO code application logic here
    }*/

    public Integer getCodigoPagAmigo() {
        return codigoPagAmigo;
    }

    public void setCodigoPagAmigo(Integer codigoPagAmigo) {
        this.codigoPagAmigo = codigoPagAmigo;
    }

    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        this.banco = banco;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getNumero_conta() {
        return numero_conta;
    }

    public void setNumero_conta(String numero_conta) {
        this.numero_conta = numero_conta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    
}
