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
public class FornecedorBD {
    Connection con;
    PreparedStatement pstm;
    ResultSet resultado;
    Conexao c = new Conexao();
    int resp;

    
    
    // OPERAÇÕES DE CRUD
    
    public List listar(){
        String sql =" select * from fornecedor";
        List<Fornecedor> lista = new ArrayList<>();
        try {
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            resultado=pstm.executeQuery();
            while(resultado.next()){
                Fornecedor cl = new Fornecedor();
                cl.setId_fornecedor(resultado.getInt(1));
                cl.setNome(resultado.getString(2));
                cl.setEmail(resultado.getString(3));
                cl.setTelefone(resultado.getInt(4));
                cl.setEndereco(resultado.getString(5));
                lista.add(cl); 
            }
            
            
        }
        catch (Exception ex) {
            System.out.println(ex);
        }
        return lista;
    }
    public int adicionar(Fornecedor cl){
        String sql="insert into fornecedor(nome, email, telefone, endereco) values(?,?,?,?)";
        try{
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            pstm.setString(1, cl.getNome());
            pstm.setString(2, cl.getEmail());
            pstm.setInt(3, cl.getTelefone());
            pstm.setString(4, cl.getEndereco());
            pstm.executeUpdate();
        } catch (Exception ex) {
        
        }
        return resp;
    }
    
    public Fornecedor listarId(int id){
        Fornecedor cl = new Fornecedor();
        String sql="select * from fornecedor where id_fornecedor = "+id;
        List<Fornecedor> lista = new ArrayList<>();
        try{
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            resultado=pstm.executeQuery();
            while(resultado.next()){
                cl.setNome(resultado.getString(2));
                cl.setEmail(resultado.getString(3));
                cl.setTelefone(resultado.getInt(4));
                cl.setEndereco(resultado.getString(5));
            }
        } catch (Exception ex) {
        
        }
        return cl;
    }
    
    public int actualizar(Fornecedor cl){
        String sql="update fornecedor set nome=?, email=?, telefone=?, endereco=? where id_fornecedor=?";
        try{
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            pstm.setString(1, cl.getNome());
            pstm.setString(2, cl.getEmail());
            pstm.setInt(3, cl.getTelefone());
            pstm.setString(4, cl.getEndereco());
            pstm.setInt(5, cl.getId_fornecedor());
            pstm.executeUpdate();
        } catch (Exception ex) {
        
        }
        return resp;
    }
    
    public void eliminar(int id){
        String sql="delete from fornecedor where id_fornecedor = "+id;
        
        try{
            con = c.conexaoBD();
            pstm = con.prepareStatement(sql);
            pstm.executeUpdate();
        } catch (Exception ex) {
        
        }
    }
}
