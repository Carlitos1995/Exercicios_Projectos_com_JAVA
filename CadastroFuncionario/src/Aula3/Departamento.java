
package Aula3;

import java.util.ArrayList;

/**
 *
 * @author hp
 */
public class Departamento {
    private int codigo;
    private String Nome;
    private ArrayList<Funcionario> ListFunc;
    
    
    
    public Departamento(){
     ListFunc = new ArrayList();
    }
    
     public Departamento(int codigo,String Nome){
        this.codigo=codigo;
        this.Nome=Nome;
        ListFunc = new ArrayList();
    }
    /**
     * @return the codigo
     */
    public int getCodigo() {
        return codigo;
    }

    /**
     * @param codigo the codigo to set
     */
    public void setCodigo(int codigo) {
        this.codigo = codigo;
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
     * @return the ListFunc
     */
    public ArrayList<Funcionario> getListFunc() {
        return ListFunc;
    }

    /**
     * @param ListFunc the ListFunc to set
     */
    public void setListFunc(ArrayList<Funcionario> ListFunc) {
        this.ListFunc = ListFunc;
    }
    
    public void addFunc(Funcionario F){
        F.setDep(this);
        ListFunc.add(F);
    }
}
