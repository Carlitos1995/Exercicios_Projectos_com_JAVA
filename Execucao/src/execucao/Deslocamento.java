
package execucao;


public enum Deslocamento {
    
    E("<-"), D("->"), P("p");
    
    public String direcao;

    private Deslocamento(String direcao) {
        this.direcao=direcao;
    }
    
}
