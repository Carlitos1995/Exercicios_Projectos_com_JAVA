/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

/**
 *
 * @author Carlos Augusto Neto
 */
public class Utente {
    
    private int Id;
    private String Nome;
    private String Sexo;
    
        public Utente(int Id, String Nome, String Sexo, String Cidade) {
        this.Id = Id;
        this.Nome = Nome;
        this.Sexo = Sexo;
        this.Cidade = Cidade;
        
    }

    public Utente() {
       // throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public int getId() {
        return Id;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String Nome) {
        this.Nome = Nome;
    }

    public String getSexo() {
        return Sexo;
    }

    public void setSexo(String Sexo) {
        this.Sexo = Sexo;
    }

    public String getCidade() {
        return Cidade;
    }

    public void setCidade(String Cidade) {
        this.Cidade = Cidade;
    }
    private String Cidade;
    
}
