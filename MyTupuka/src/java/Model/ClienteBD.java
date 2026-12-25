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
public class ClienteBD {

    Connection con;
    PreparedStatement pstm;
    ResultSet resultado;
    Conexao c = new Conexao();
    int resp;

    public Cliente validar(String email, String password) {
        Cliente cliente = new Cliente();
        String sql = "SELECT * FROM cliente WHERE email = ? AND password = ?";
        con = c.conexaoBD();//ligar a conexão
        try {
            pstm = con.prepareStatement(sql);
            pstm.setString(1, email);
            pstm.setString(2, password);
            resultado = pstm.executeQuery();
            while (resultado.next()) {
                cliente.setId_cliente(resultado.getInt("id_cliente"));
                cliente.setNome(resultado.getString("nome"));
                cliente.setEmail(resultado.getString("email"));
                cliente.setPassword(resultado.getString("password"));
                cliente.setTelefone(resultado.getInt("telefone"));
                cliente.setEndereco(resultado.getString("endereco"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return cliente;
    }
    
    // OPERAÇÕES DE CRUD
    public List listarTotalC(){
        String sql =" SELECT COUNT(id_cliente) FROM cliente";
        List<Cliente> listaT = new ArrayList<>();
        try {
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            resultado=pstm.executeQuery();
        }
        catch (Exception ex) {
            System.out.println(ex);
        }
        return listaT;
    }
    
    
    public List listar(){
        String sql =" select * from cliente";
        List<Cliente> lista = new ArrayList<>();
        try {
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            resultado=pstm.executeQuery();
            while(resultado.next()){
                Cliente cl = new Cliente();
                cl.setId_cliente(resultado.getInt(1));
                cl.setNome(resultado.getString(2));
                cl.setEmail(resultado.getString(3));
                cl.setPassword(resultado.getString(4));
                cl.setTelefone(resultado.getInt(5));
                cl.setEndereco(resultado.getString(6));
                lista.add(cl); 
            }
            
            
        }
        catch (Exception ex) {
            System.out.println(ex);
        }
        return lista;
    }
    public int adicionar(Cliente cl){
        String sql="insert into cliente(nome, email, password, telefone, endereco) values(?,?,?,?,?)";
        try{
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            pstm.setString(1, cl.getNome());
            pstm.setString(2, cl.getEmail());
            pstm.setString(3, cl.getPassword());
            pstm.setInt(4, cl.getTelefone());
            pstm.setString(5, cl.getEndereco());
            pstm.executeUpdate();
        } catch (Exception ex) {
        
        }
        return resp;
    }
    
    public Cliente listarId(int id){
        Cliente cl = new Cliente();
        String sql="SELECT COUNT(id_cliente) FROM cliente"+id;
        List<Cliente> lista = new ArrayList<>();
        try{
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            resultado=pstm.executeQuery();
            while(resultado.next()){
                cl.setNome(resultado.getString(2));
                cl.setEmail(resultado.getString(3));
                cl.setPassword(resultado.getString(4));
                cl.setTelefone(resultado.getInt(5));
                cl.setEndereco(resultado.getString(6));
                lista.add(cl);
            }
        } catch (Exception ex) {
        
        }
        return cl;
    }
    
    public Cliente contarId(int id){
        Cliente cl = new Cliente();
        String sql="select * from cliente where id_cliente = "+id;
        List<Cliente> lista = new ArrayList<>();
        try{
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            resultado=pstm.executeQuery();
            while(resultado.next()){
                cl.setNome(resultado.getString(2));
                cl.setEmail(resultado.getString(3));
                cl.setPassword(resultado.getString(4));
                cl.setTelefone(resultado.getInt(5));
                cl.setEndereco(resultado.getString(6));
                lista.add(cl);
            }
        } catch (Exception ex) {
        
        }
        return cl;
    }
    
    public int actualizar(Cliente cl){
        String sql="update cliente set nome=?, email=?, password=?, telefone=?, endereco=? where id_cliente=?";
        try{
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            pstm.setString(1, cl.getNome());
            pstm.setString(2, cl.getEmail());
            pstm.setString(3, cl.getPassword());
            pstm.setInt(4, cl.getTelefone());
            pstm.setString(5, cl.getEndereco());
            pstm.setInt(6, cl.getId_cliente());
            pstm.executeUpdate();
        } catch (Exception ex) {
        
        }
        return resp;
    }
    
    public void eliminar(int id){
        String sql="delete from cliente where id_cliente = "+id;
        
        try{
            con = c.conexaoBD();
            pstm = con.prepareStatement(sql);
            pstm.executeUpdate();
        } catch (Exception ex) {
        
        }
    }
    
    
}
