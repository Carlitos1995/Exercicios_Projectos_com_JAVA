/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pagamigo.Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author user
 */
public class Conexao {
    
    
    public Connection conexaoBD(){
        Connection conn = null;
        
        try{ //Conectado
            String url = "jdbc:mysql://localhost:3306/bd_pagamigo?user=root&password=";
            conn = DriverManager.getConnection(url);
            
        } catch(SQLException erro){
            JOptionPane.showMessageDialog(null, "ConexaoBD " + erro.getMessage());
        }
        return conn;
    }
}
