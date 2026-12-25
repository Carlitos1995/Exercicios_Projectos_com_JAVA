/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pagamigo.Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import pagamigo.Controler.PagAmigo;

/**
 *
 * @author user
 */
public class PagAmigoBD {
    
    Connection conn;
    PreparedStatement pstm;
    
    //CRIAR CONTA
    public void criarConta(PagAmigo L){
        
        String sql = "insert into conta(banco, titular, numero_conta, saldo) values (?,?,?,?)";
        conn = new Conexao().conexaoBD();
        
        try {
            
            pstm = conn.prepareStatement(sql);
            pstm.setString(1, L.getBanco());
            pstm.setString(2, L.getTitular());
            pstm.setString(3, L.getNumero_conta());
            pstm.setDouble(4, L.getSaldo());
            
            pstm.execute();
            pstm.close();
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null,"PagamigoBD erro ao cadastar conta" + e);
        }
    }
    
    //LISTAR CONTA
    public List<PagAmigo> listarConta(){
        //String sql = "select * from conta";
        String sql = "SELECT * FROM pagamento p, conta c WHERE p.codigo_conta = c.codigo_conta ORDER BY codigo_pagamento DESC";
        conn = new Conexao().conexaoBD();
        pstm = null;
        
        ResultSet resultado = null;
        List<PagAmigo> dados = new ArrayList<>();
        
        try {
            pstm = conn.prepareStatement(sql);
            resultado = pstm.executeQuery();
            
            while(resultado.next()){
                PagAmigo  P = new PagAmigo();
                P.setCodigoPagAmigo(resultado.getInt("codigo_conta"));
                P.setBanco(resultado.getString("banco"));
                P.setTitular(resultado.getString("titular"));
                P.setNumero_conta(resultado.getString("numero_conta"));
                P.setSaldo(resultado.getDouble("saldo"));
                dados.add(P);
            }
            
        } catch (SQLException e) {
            Logger.getLogger(PagAmigoBD.class.getName()).log(Level.SEVERE, null, e);
                    
        } 
        
        return dados;
            
    }
    
    //ELIMINAR CONTA
    public void eliminarConta(PagAmigo P, Integer codigo) {
        String sql = "DELETE FROM conta WHERE codigo_conta = "+codigo+" ";
        conn = new Conexao().conexaoBD();
        
        try {
            
            pstm = conn.prepareStatement(sql);
            JOptionPane.showMessageDialog(null, " Eliminado com sucesso!!! "); 

            pstm.execute();
            pstm.close();
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null," PagamigoBD erro ao eliminar conta " + e);
        }
    }
    
    //DEPOSITAR SALDO
    public void depositarSaldo(PagAmigo P, Integer codigo){
        
        String sql = "UPDATE conta SET saldo = ?  WHERE codigo_conta = "+codigo+" ";
        conn = new Conexao().conexaoBD();
        
        try {
            
            pstm = conn.prepareStatement(sql);
            pstm.setDouble(1, P.getSaldo());
            JOptionPane.showMessageDialog(null, " Depósito feito com sucesso!!! "); 

            pstm.executeUpdate();
            pstm.close();
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null,"PagamigoBD erro ao depositar valor " + e);
        }
    }
    
    //PAGAMENTO
    public void pagamento(PagAmigo P, Integer codigo){
        
        String sql = "select * from conta";
        String sql2 = "insert into pagamento(codigo_conta, valor) values (?,?)";
        conn = new Conexao().conexaoBD();
        ResultSet r = null;
        List<ResultSet> dados = new ArrayList<>();
        
        try {
            
            pstm = conn.prepareStatement(sql);
            r = pstm.executeQuery();
            int i=0;
            while(r.next()){
                dados.add(r);
                JOptionPane.showMessageDialog(null," Ok "+pstm);
                i++;
                
            }
            /*pstm.setString(1, P.getBanco());
            pstm.setString(2, P.getTitular());
            pstm.setString(3, P.getNumero_conta());
            pstm.setDouble(4, P.getSaldo());*/
            
            pstm.execute();
            pstm.close();
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null,"PagamigoBD erro ao cadastar conta" + e);
        }
    }
    
}
