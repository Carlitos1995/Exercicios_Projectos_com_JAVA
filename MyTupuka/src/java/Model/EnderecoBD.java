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
public class EnderecoBD {
    
    Connection con;
    PreparedStatement pstm;
    ResultSet resultado;
    Conexao c = new Conexao();
    int resp;
    
    public List listar(){
        String sql =" select e.id_endereco, e.bairro, e.municipio, e.provincia, e.pais from endereco e";
        List<Endereco> lista = new ArrayList<>();
        try {
            con=c.conexaoBD();
            pstm=con.prepareStatement(sql);
            resultado=pstm.executeQuery();
            while(resultado.next()){
                Endereco e = new Endereco();
                e.setId_endereco(resultado.getInt(1));
                e.setBairro(resultado.getString(2));
                e.setMunicipio(resultado.getString(3));
                e.setProvincia(resultado.getString(4));
                e.setPais(resultado.getString(5));
                lista.add(e); 
            }
            
            
        }
        catch (Exception ex) {
            System.out.println(ex);
        }
        return lista;
    }
}
