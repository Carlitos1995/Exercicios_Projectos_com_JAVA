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
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author HP
 */
public class ProdutoBD {
    
    Connection con;
    PreparedStatement pstm;
    ResultSet resultado;
    Conexao c = new Conexao();
    int resp;
    
    // OPERAÇÕES DE CRUD
    
    public List listarProduto(){
        String sql =" select p.id_produto, p.codigo_barra, f.nome, p.descricao, p.preco, p.qtd, p.estado from produto p, fornecedor f where p.id_fornecedor = f.id_fornecedor";
        List<Produto> lista = new ArrayList<>();
        try {
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            resultado=pstm.executeQuery();
            while(resultado.next()){
                Produto p = new Produto();
                p.setId_produto((resultado.getInt(1)));
                p.setCodigo_barra(resultado.getString(2));
                p.setFornecedor(resultado.getString(3));
                p.setDescricao(resultado.getString(4));
                p.setPreco(resultado.getDouble(5));
                p.setQtd(resultado.getInt(6));
                p.setEstado(resultado.getString(7));
                lista.add(p); 
            }
            
            
        }
        catch (Exception ex) {
            System.out.println(ex);
        }
        return lista;
    }
    public int adicionarProduto(Produto p){
        String sql="insert into produto(codigo_barra, descricao, preco, qtd, estado, id_fornecedor) values(?,?,?,?,?,?)";
        try{
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            //System.out.println(p);
            pstm.setString(1, p.getCodigo_barra());
            pstm.setString(2, p.getDescricao());
            pstm.setDouble(3, p.getPreco());
            pstm.setInt(4, p.getQtd());
            pstm.setString(5, p.getEstado());
            pstm.setInt(6, Integer.parseInt(p.getFornecedor()));
            pstm.executeUpdate();
        } catch (Exception ex) {
        
        }
        return resp;
    }
    
    public Produto listarId(int id){
        Produto p = new Produto();
        String sql="select * from produto where id_produto = "+id;
        List<Produto> lista = new ArrayList<>();
        try{
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            resultado=pstm.executeQuery();
            while(resultado.next()){
                p.setDescricao(resultado.getString(2));
                p.setPreco(resultado.getDouble(3));
                p.setQtd(resultado.getInt(4));
                p.setEstado(resultado.getString(5));
                p.setFornecedor(resultado.getString(6));
                lista.add(p);
            }
        } catch (Exception ex) {
        
        }
        return p;
    }
    
    public int actualizarProduto(Produto p){
        String sql="update cliente set descricao=?, preco=?, qtd=?, estado=?, fornecedor=? where id_produto=?";
        try{
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            pstm.setString(1, p.getDescricao());
            pstm.setDouble(2, p.getPreco());
            pstm.setInt(3, p.getQtd());
            pstm.setString(4, p.getEstado());
            pstm.setInt(5, Integer.parseInt(p.getFornecedor()));
            pstm.executeUpdate();
        } catch (Exception ex) {
        
        }
        return resp;
    }
    
    public void eliminarProduto(int id){
        String sql="delete from produto where id_produto = "+id;
        
        try{
            con = c.conexaoBD();
            pstm = con.prepareStatement(sql);
            pstm.executeUpdate();
        } catch (Exception ex) {
        
        }
    }
    
}
