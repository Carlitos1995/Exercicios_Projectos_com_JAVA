/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Carlos Augusto Neto
 */
public class Conexao {
    
     Connection con;
    String url = "jdbc:mysql://localhost:3306/bd_mytupuka";
    String utilizador = "root";
    String chave = "";
    
     public Connection conexaoBD(){
        
        try{ //Conectado
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url,utilizador,chave);   
        } catch(ClassNotFoundException e){
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, e);
        } catch(SQLException e){
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, e);
        }
        return con;
    }
}
