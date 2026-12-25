/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import java.util.List;

/**
 *
 * @author HP
 */
public interface Imetodos {
    
    boolean  InserirProduto(Produto  produto);
    List<Produto> GetProduto(int idProduto);
    List<Produto> GetTodosProduto();
    boolean  AlterarProduto(int idProduto);
    
    boolean   InserirCliente(Cliente cliente);
    List<Cliente> GetCliente(int idCliente);
    List<Cliente> GetTodosCliente();
    boolean  AlterarCliente(int idCliente);
    
    boolean Login(String cliente, String password);
    boolean AlterarCliente(int idCliente, Cliente cliente);
    
    
    boolean   InserirVenda(Venda  venda);
    List<Venda> GetVenda(int idCliente);
    List<Venda> GetTodasVendas();
    
}
