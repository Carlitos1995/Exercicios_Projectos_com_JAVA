/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import Config.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author HP
 */
public class Metodos implements Imetodos {
    
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    Conexao c = new Conexao();
    
    @Override
    public boolean InserirProduto(Produto produto) 
    {
           String sql = "InserirProduto";
        try {
            con = c.conexaoBD();//ligar a conexão
            ps=con.prepareStatement(sql);
            ps.setString(1, produto.getDescricao());
            ps.setDouble(2, produto.getPreco());
            ps.setInt(3, produto.getQtd());      
            ps.executeUpdate();
        } catch (Exception e) 
        {
            e.printStackTrace();
        }

        return true;
    }

    @Override
    public List<Produto> GetProduto(int idProduto) 
    {
       
      String sql = "GetProduto";
      List<Produto>lista=new ArrayList<>();
        try {
             con = c.conexaoBD();//ligar a conexão
            ps=con.prepareStatement(sql);
            rs=ps.executeQuery();
            while(rs.next()){
                Produto produto = new Produto();
                produto.setDescricao(rs.getString(1));
                produto.setPreco(rs.getDouble(2));
                produto.setQtd(rs.getInt(3));
               
                lista.add(produto);
            }
            
        } 
        catch (Exception e) 
        {
            e.getMessage();
        }
        return lista;
        
        
    
    }

    @Override
    public List<Produto> GetTodosProduto() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean AlterarProduto(int idProduto) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean InserirCliente(Cliente cliente) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<Cliente> GetCliente(int idCliente) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<Cliente> GetTodosCliente() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean AlterarCliente(int idCliente) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean Login(String cliente, String password) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean AlterarCliente(int idCliente, Cliente cliente) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean InserirVenda(Venda venda) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<Venda> GetVenda(int idCliente) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<Venda> GetTodasVendas() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
}
