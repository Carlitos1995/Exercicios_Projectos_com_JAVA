/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package universidade;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;


public class Funcionario implements Serializable{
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
        ListaFuncio=new ArrayList<>();
    }
     public Funcionario(String nome,char genero, String dataNascimento, String estadoCivil, String Categoria,String funcao,String organismo,String dataAdmissao,String nivelAcademico){
        this.nomeCompleto=nome;
        this.genero=genero;
        this.dataNascimento=dataNascimento;
        this.estadoCivil=estadoCivil;
        this.Categoria=Categoria;
        this.funcao=funcao;
        this.organismo=organismo;
        this.dataAdmissao=dataAdmissao;
        this.nivelAcademico=nivelAcademico;
        
    }

    Funcionario(String text, int gr, String text0, int es, int ct, int fc, int or, String text1, int nA) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
     
     @Override
    public String toString() {
        return "Funcionario{" + "nomeCompleto=" + nomeCompleto + ", genero=" + genero + ", dataNascimento=" + dataNascimento + ", estadoCivil=" + estadoCivil + ", Categoria=" + Categoria + ", funcao=" + funcao + ", organismo=" + organismo + ", dataAdmissao=" + dataAdmissao + ", nivelAcademico=" + nivelAcademico + ", ListaFuncio=" + ListaFuncio + '}';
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
    
    public static void EscF(Funcionario ff) throws FileNotFoundException, IOException {
        // ESCREVER NO FICHEIRO
        
        FileOutputStream f = new FileOutputStream ("C:\\Users\\GILBERTO FERREIRA\\Documents\\NetBeansProjects\\Universidade\\build\\classes\\Ficheiros\\Funcionario.txt");
        ObjectOutputStream esqO = new ObjectOutputStream(f);
        
        esqO.writeObject(ff);
        
        esqO.close();
    }
    
    public static void lerF() throws FileNotFoundException, IOException, ClassNotFoundException{
         
        FileInputStream f1 = new FileInputStream("C:\\Users\\GILBERTO FERREIRA\\Documents\\NetBeansProjects\\Universidade\\build\\classes\\Ficheiros\\Funcionario.txt");
        ObjectInputStream ob = new ObjectInputStream(f1);
        
        ArrayList<Object> OB= new ArrayList<>();
        OB.add(ob.readObject());
        System.out.println(OB);
        
    }

   
    
}
