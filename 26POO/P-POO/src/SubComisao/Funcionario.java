/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package SubComisao;

import java.util.ArrayList;

/**
 *
 * @author GILBERTO FERREIRA
 */
public class Funcionario {
    private String nomeCompleto;
    private char   genero;
    private String dataNascimento;
    private String estadoCivil;
    private String Categoria;
    private String funcao;
    private String organismo;
    private String dataAdmissao;
    private String nivelAcademico;
    private ArrayList <Funcionario> ListaFuncio;
    
    
    public Funcionario(){
        
    }
     public Funcionario(String nome,char genero, String funcao, String organismo, String dataA, String nivelA){
        this.nomeCompleto=nome;this.genero=genero;this.dataAdmissao=dataA;
        this.funcao=funcao;this.organismo=organismo;
        this.nivelAcademico=nivelA;
        ListaFuncio=new ArrayList<>();
    }
     
    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public char getGenero() {
        return genero;
    }

    public void setGenero(char genero) {
        this.genero = genero;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public String getCategoria() {
        return Categoria;
    }

    public void setCategoria(String Categoria) {
        this.Categoria = Categoria;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }

    public String getOrganismo() {
        return organismo;
    }
    public void setOrganismo(String organismo) {
        this.organismo = organismo;
    }

    public String getDataAdmissao() {
        return dataAdmissao;
    }

    public void setDataAdmissao(String dataAdmissao) {
        this.dataAdmissao = dataAdmissao;
    }

    public String getNivelAcademico() {
        return nivelAcademico;
    }

    public void setNivelAcademico(String nivelAcademico) {
        this.nivelAcademico = nivelAcademico;
    }

    public ArrayList <Funcionario> getListaFuncio() {
        return ListaFuncio;
    }

    public void setListaFuncio(ArrayList <Funcionario> ListaFuncio) {
        this.ListaFuncio = ListaFuncio;
    }
    public void adicionarFuncio(Funcionario F){
        ListaFuncio.add(F);
}
    
}
