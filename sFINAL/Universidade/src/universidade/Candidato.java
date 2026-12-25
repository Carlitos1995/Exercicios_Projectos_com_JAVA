
package universidade;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;


public class Candidato implements Serializable {
    private String nome;
    private char genero;
    private String dataNascimento;
    private int telefone;
    private String email;
    private String documento;
    private int numeroInterno;
    private int numeroOpcoes;
  
    private ArrayList<Candidato> ListaCandidatos;   
    static ArrayList<Object> OB= new ArrayList<>();
    Set<Integer> numIntsort = new TreeSet<Integer> () ;
 
    public int sortNumInt(){
 
    Random r = new Random () ;
    final int H = 4000 ; // sorteia entre 150000 e 1550000
    final int L = 1000 ;
    int result;
    do {
        result = r.nextInt ( H ) + L;
    }while ( this.numIntsort.add ( Integer.valueOf(result))==false && (result>H)==true) ;
    
    return result;
    }
    public Candidato(){
        ListaCandidatos=new ArrayList<>();
    }
    public Candidato(int numInt,String nome,char genero,int numOp,String dataNascimento,int telefone,String email,String documento){
        this.numeroInterno=numInt;
        this.nome=nome;
        this.genero=genero;
        this.numeroOpcoes=numOp;
        this.dataNascimento=dataNascimento;
        this.telefone=telefone;
        this.email=email;
        this.documento=documento;
    }
    @Override
    public String toString() {
        return "Candidato{" + "nome=" + nome + ", genero=" + genero + ", dataNascimento=" + dataNascimento + ", telefone=" + telefone + ", email=" + email + ", documento=" + documento + ", numeroInterno=" + numeroInterno + ", numeroOpcoes=" + numeroOpcoes + '}';
    }

   
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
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

    public int getTelefone() {
        return telefone;
    }

    public void setTelefone(int telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDocumento() {
        return documento;
    }

 
    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public int getNumeroInterno() {
        return numeroInterno;
    }
    
    public void setNumeroInterno() {
        this.numeroInterno = sortNumInt();
    }

    public int getNumeroOpcoes() {
        return numeroOpcoes;
    }

    public void setNumeroOpcoes(int numeroOpcoes) {
        this.numeroOpcoes = numeroOpcoes;
    }

    /**
     * @return the ListaCandidatos
     */
    public ArrayList<Candidato> getListaCandidatos() {
        return ListaCandidatos;
    }

    /**
     * @param ListaCandidatos the ListaCandidatos to set
     */
    public void setListaCandidatos(ArrayList<Candidato> ListaCandidatos) {
        this.ListaCandidatos = ListaCandidatos;
    }
    
    public void AddCandidato(Candidato Cand){
        ListaCandidatos.add(Cand);
    }
    public enum genero{
        M,F;
        public String descricao;
    }
    
        public static void EscreverFc(Candidato c) throws FileNotFoundException, IOException {
        // ESCREVER NO FICHEIRO
        
        FileOutputStream f = new FileOutputStream ("C:\\Users\\GILBERTO FERREIRA\\Documents\\NetBeansProjects\\Universidade\\build\\classes\\Ficheiros\\candidatos.txt");
        ObjectOutputStream esqO = new ObjectOutputStream(f);
        
        esqO.writeObject(c);
        
        esqO.close();
    }
    
    public static void lerFc() throws FileNotFoundException, IOException, ClassNotFoundException{
         
        FileInputStream f1 = new FileInputStream("C:\\Users\\GILBERTO FERREIRA\\Documents\\NetBeansProjects\\Universidade\\build\\classes\\Ficheiros\\candidatos.txt");
        ObjectInputStream ob = new ObjectInputStream(f1);
        OB.add(ob.readObject());
        
    }

}

  
