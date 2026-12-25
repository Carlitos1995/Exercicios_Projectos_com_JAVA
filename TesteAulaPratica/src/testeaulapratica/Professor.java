
package testeaulapratica;


public class Professor {
    private String nome;
    private char genero;
    private Disciplina disciplina;
     private Disciplina discipli[];
    
    public void setNome(String nome){
        this.nome= nome;
    }
    
    public String getNome(){return this.nome;}
    
    public void setGenero(char genero){
        this.genero=genero; 
   }
    
   public int getGenero(){return this.genero;}

    /**
     * @return the disciplina
     */
    public Disciplina getDisciplina() {
        return this.disciplina;
    }

    /**
     * @param disciplina the disciplina to set
     */
    public void setDisciplina(Disciplina disciplina) {
        this.disciplina = disciplina;
    }

    @Override
    public String toString() {
        return "Professor{" + "nome=" + this.nome + ", genero=" + this.genero + ", disciplina=" + this.disciplina + '}';
    }

    /**
     * @return the discipli
     */
    public Disciplina[] getDiscipli() {
        return discipli;
    }

    /**
     * @param discipli the discipli to set
     */
    public void setDiscipli(Disciplina[] discipli) {
        this.discipli = discipli;
    }
    
}
