
package universidade;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class Curso implements Serializable{
    private int codInterno;
    private String nome;
    private String sigla;
    private String turno;
    private ArrayList <Curso> ListaCurso;

    public void setListaCurso(ArrayList<Curso> ListaCurso) {
        this.ListaCurso = ListaCurso;
    }

    public ArrayList<Curso> getListaCurso() {
        return ListaCurso;
    }

   
    
     public Curso(){
         ListaCurso=new ArrayList<>();
     }
    
    public Curso(int codInterno,String nome,String sigla,String turno){
        this.codInterno= codInterno;
        this.nome=nome;
        this.sigla=sigla;
        this.turno=turno;
    }
    
     @Override
    public String toString() {
        return "Curso{" + "codInterno=" + codInterno + ", nome=" + nome + ", sigla=" + sigla + ", turno=" + turno + ", ListaCurso=" + ListaCurso + '}';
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
    
    public static void Cc(Curso c) throws FileNotFoundException, IOException {
        // ESCREVER NO FICHEIRO
        
        FileOutputStream f = new FileOutputStream ("C:\\Users\\hp\\Documents\\NetBeansProjects\\Universidade\\src\\Ficheiros\\Curso.txt");
        ObjectOutputStream esqO = new ObjectOutputStream(f);
        
        esqO.writeObject(c);
        
        esqO.close();
    }
    
    public static void lerC() throws FileNotFoundException, IOException, ClassNotFoundException{
         
        FileInputStream f1 = new FileInputStream("C:\\Users\\hp\\Documents\\NetBeansProjects\\Universidade\\src\\Ficheiros\\Curso.txt");
        ObjectInputStream ob = new ObjectInputStream(f1);
        
        ArrayList<Object> OB= new ArrayList<>();
        OB.add(ob.readObject());
        System.out.println(OB);
        
    }
}
