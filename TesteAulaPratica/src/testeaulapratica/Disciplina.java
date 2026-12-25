
package testeaulapratica;


public class Disciplina {
    private String nome;
    private String sigla;
    
     public void setNome(String nome){
        this.nome= nome;
    }
    
    public String getNome(){return this.nome;}
    
    
    public void setSigla(String sigla){
        this.sigla= sigla;
    }
    
    public String getSigla(){return this.sigla;}

    @Override
    public String toString() {
        return "Disciplina{" + "nome=" + this.nome + ", sigla=" + this.sigla + '}';
    }
    
    
}
