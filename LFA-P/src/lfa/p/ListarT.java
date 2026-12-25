
package lfa.p;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author hp
 */
public class ListarT implements Serializable{
    private String nome;
    
    private ArrayList <ListarT> ListaTransicao;
    
     public ListarT(){
        ListaTransicao =new ArrayList<>();
    }
     
     public ListarT(String nome){
        this.nome=nome;
    }

    @Override
    public String toString() {
        return "ListarT{" + "nome=" + getNome() + ", ListaTransicao=" + getListaTransicao() + '}';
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
     * @return the ListaTransicao
     */
    public ArrayList <ListarT> getListaTransicao() {
        return ListaTransicao;
    }

    /**
     * @param ListaTransicao the ListaTransicao to set
     */
    public void setListaTransicao(ArrayList <ListarT> ListaTransicao){
        this.ListaTransicao = ListaTransicao;
    }
    
    
    public static void EscF(ListarT ff) throws FileNotFoundException, IOException {
        // ESCREVER NO FICHEIRO
        
        FileOutputStream f = new FileOutputStream ("C:\\Users\\hp\\Documents\\NetBeansProjects\\Universidade\\src\\Ficheiros\\Funcionario.txt");
        ObjectOutputStream esqO = new ObjectOutputStream(f);
        
        esqO.writeObject(ff);
        
        esqO.close();
    }
    
    public static void lerF() throws FileNotFoundException, IOException, ClassNotFoundException{
         
        FileInputStream f1 = new FileInputStream("C:\\Users\\hp\\Documents\\NetBeansProjects\\Universidade\\src\\Ficheiros\\Funcionario.txt");
        ObjectInputStream ob = new ObjectInputStream(f1);
        
        ArrayList<Object> OB= new ArrayList<>();
        OB.add(ob.readObject());
        System.out.println(OB);
        
    }
    
    
    
    
    
    
}
