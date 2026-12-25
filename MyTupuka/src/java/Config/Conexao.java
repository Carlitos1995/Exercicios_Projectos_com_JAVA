/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Config;

import Model.ClienteBD;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author user
 */
public class Conexao {
    
    Connection con;
    String url = "jdbc:mysql://localhost:3306/bd_mytupuka";
    String user = "root";
    String pass = "";
    
    
    public Connection conexaoBD(){
        
        try{ //Conectado
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url,user,pass);   
        } catch(ClassNotFoundException e){
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, e);
        } catch(SQLException e){
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, e);
        }
        return con;
    }
    
    
    /*private Connection connection = null;
    private static Conexao instance = null;
    
    public Conexao() throws Exception{
        String url="jdbc:mysql://localhost:3306/bd_mytupuka";
        Class.forName("com.mysql.cj.jdbc.Driver");
        connection = DriverManager.getConnection(url, "root", "");
    }
    
    public static Conexao getInstance() throws Exception{
        if(instance==null){
            instance=new Conexao();
        }
        return instance;
    }
    
    public Connection getConnetion(){
        return connection;
    }
    
    protected void finalize() throws Throwable{
        if(!connection.isClosed()){
            connection.close();
            connection=null;
        }
        super.finalize();
    }*/
}
