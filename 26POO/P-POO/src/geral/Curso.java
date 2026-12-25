/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package geral;

import java.util.ArrayList;

/**
 *
 * @author hp
 */
public class Curso {
    private int codInterno;
    private String nome;
    private String sigla;
    private String turno;
    private ArrayList <Curso> Curso;
    
    public Curso(int codInterno,String nome,String sigla,String turno){
        this.codInterno= codInterno;
        this.nome=nome;
        this.sigla=sigla;
        this.turno=turno;
    }
    
    public Curso(){

    }
    
    
    /**
     * @return the codInterno
     */
    public int getCodInterno() {
        return codInterno;
    }

    /**
     * @param codInterno the codInterno to set
     */
    public void setCodInterno(int codInterno) {
        this.codInterno = codInterno;
    }

    /**
     * @return the nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome the nome to set
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * @return the sigla
     */
    public String getSigla() {
        return sigla;
    }

    /**
     * @param sigla the sigla to set
     */
    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    /**
     * @return the turno
     */
    public String getTurno() {
        return turno;
    }

    /**
     * @param turno the turno to set
     */
    public void setTurno(String turno) {
        this.turno = turno;
    }
}
