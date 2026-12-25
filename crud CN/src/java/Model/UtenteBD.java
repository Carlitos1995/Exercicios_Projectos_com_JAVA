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
 * @author Carlos Augusto Neto
 */
public class UtenteBD {
    Connection con;
    PreparedStatement pstm;
    ResultSet resultado;
    Conexao c = new Conexao();
    int resp;

    
    
    // OPERAÇÕES DE CRUD
    
    public List listar(){
        String sql =" select * from cadastros";
        List<Utente> lista = new ArrayList<>();
        try {
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            resultado=pstm.executeQuery();
            while(resultado.next()){
                Utente cl = new Utente();
                cl.setId(resultado.getInt(1));
                cl.setNome(resultado.getString(2));
                cl.setSexo(resultado.getString(3));
                cl.setCidade(resultado.getString(4));
                lista.add(cl); 
            }
            
            
        }
        catch (Exception ex) {
            System.out.println(ex);
        }
        return lista;
    }
    public int adicionar(Utente cl){
        String sql="insert into cadastros(Nome, Sexo, Cidade) values(?,?,?,?)";
        try{
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            pstm.setString(1, cl.getNome());
            pstm.setString(2, cl.getSexo());
            pstm.setString(3, cl.getCidade());
            pstm.executeUpdate();
        } catch (Exception ex) {
        
        }
        return resp;
    }
    
    public Utente listarId(int id){
        Utente cl = new Utente();
        String sql="select * from cadastros where Id = "+id;
        List<Utente> lista = new ArrayList<>();
        try{
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            resultado=pstm.executeQuery();
            while(resultado.next()){
                cl.setNome(resultado.getString(2));
                cl.setSexo(resultado.getString(3));
                cl.setCidade(resultado.getString(4));
            }
        } catch (Exception ex) {
        
        }
        return cl;
    }
    
    public int actualizar(Utente cl){
        String sql="update cadastros set Nome=?, Sexo=?, Cidade=?";
        try{
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            pstm.setString(1, cl.getNome());
            pstm.setString(2, cl.getSexo());
            pstm.setString(3, cl.getCidade());
            pstm.executeUpdate();
        } catch (Exception ex) {
        
        }
        return resp;
    }
    
    public void eliminar(int id){
        String sql="delete from cadastros where Id = "+id;
        
        try{
            con = c.conexaoBD();
            pstm = con.prepareStatement(sql);
            pstm.executeUpdate();
        } catch (Exception ex) {
        
        }
    }
}
