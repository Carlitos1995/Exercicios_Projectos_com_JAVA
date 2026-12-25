
package execucao;

//Classe Transicao
public class Transicao {
    private String Origem;
    private String Destino;
    private Peso peso;

    /**
     * @return the Origem
     */
    public String getOrigem() {
        return Origem;
    }

    /**
     * @param Origem the Origem to set
     */
    public void setOrigem(String Origem) {
        this.Origem = Origem;
    }

    /**
     * @return the Destino
     */
    public String getDestino() {
        return Destino;
    }

    /**
     * @param Destino the Destino to set
     */
    public void setDestino(String Destino) {
        this.Destino = Destino;
    }

    /**
     * @return the peso
     */
    public Peso getPeso() {
        return peso;
    }

    /**
     * @param peso the peso to set
     */
    public void setPeso(Peso peso) {
        this.peso = peso;
    }
    
}
