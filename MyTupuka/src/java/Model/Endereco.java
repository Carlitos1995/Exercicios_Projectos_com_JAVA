/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

/**
 *
 * @author HP
 */
public class Endereco {
    private int id_endereco;
    private String bairro;
    private String municipio;
    private String provincia;
    private String pais;

    public Endereco(int id_endereco, String bairro, String municipio, String provincia, String pais) {
        this.id_endereco = id_endereco;
        this.bairro = bairro;
        this.municipio = municipio;
        this.provincia = provincia;
        this.pais = pais;
    }

    Endereco() {
        
    }

    public int getId_endereco() {
        return id_endereco;
    }

    public void setId_endereco(int id_endereco) {
        this.id_endereco = id_endereco;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }
    
    
    
}
