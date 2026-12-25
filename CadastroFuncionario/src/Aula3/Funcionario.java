/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Aula3;
/**
 *
 * @author hp
 */
public class Funcionario {
    private int Matricula;
    private String Nome;
    private Departamento Dep;
    
    public Funcionario(){
    
    }
    public Funcionario(int Matricula,String Nome){
        this.Matricula= Matricula;
        this.Nome=Nome;
    }
    /**
     * @return the Matricula
     */
    public int getMatricula() {
        return Matricula;
    }

    /**
     * @param Matricula the Matricula to set
     */
    public void setMatricula(int Matricula) {
        this.Matricula = Matricula;
    }

    /**
     * @return the Nome
     */
    public String getNome() {
        return Nome;
    }

    /**
     * @param Nome the Nome to set
     */
    public void setNome(String Nome) {
        this.Nome = Nome;
    }

    /**
     * @return the Dep
     */
    public Departamento getDep() {
        return Dep;
    }

    /**
     * @param Dep the Dep to set
     */
    public void setDep(Departamento Dep) {
        this.Dep = Dep;
    }
    
    
    
}
