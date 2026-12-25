   
package pj_maquina_de_turing;

import java.util.Scanner;

/**
 *
 * @author Carlos Augusto Neto
 */
public class PJ_Maquina_de_Turing {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner entrada = new Scanner(System.in);
        int max = 100;
        String[] estados = new String[max];
        String estadoInicial;
        String[] estadosFinais = new String[max];
        int qtEstados, qtEstadosF, qtAlfabeto, qtAlfabetoAux;
        String[] alfabeto = new String[max];
        String[] alfabetoAux = new String[max];
        String branco, inicio;
        int qtTransicao;
        int deslocamentoEsquerda, deslocamentoDireita;
        String[][] transicao = new String[max][max];




        // Quantidade de estados da maquina de Turing
        System.out.println("Digite a quantidade de Estados: ");
        qtEstados = entrada.nextInt();

        
       entrada.nextLine(); 
        for (int i = 0; i < qtEstados; i++) {
            System.out.println("Digite o nome do " + (i + 1) + "º estado: ");
            estados[i] = entrada.nextLine();
        }

        System.out.println("-----------------------------------------");
        // Mostrar  valores que esta no vetor
        for (int i = 0; i < qtEstados; i++) {
            System.out.println("Estado " + (i + 1) + " = " + estados[i]);
        }
        System.out.println("-----------------------------------------");
        
        // Pedir o estado inicial
        System.out.println("Digite o estado Inicial: ");
        estadoInicial = entrada.nextLine();

        System.out.println("-----------------------------------------");
        
        // Pedir a quantidade de estados finais
        System.out.println("Digite a quantidade de estados finais que pretendes ou o estado de parada: ");
        qtEstadosF = entrada.nextInt();
        System.out.println("-----------------------------------------");

        if (qtEstadosF > qtEstados) {
            System.out.println("Quantidade final ,não deve ser maior que a inicial");
        } else {

            entrada.nextLine(); // "Limpar" uma linha inteira do buffer
            for (int i = 0; i < qtEstadosF; i++) {
                System.out.println("Digite os estados finais: ");
                estadosFinais[i] = entrada.nextLine();
            }
        System.out.println("----------------------------------------\n");
          //Mostrar ou listar os estados Finais
            for (int i = 0; i < qtEstadosF; i++) {
                System.out.println("Estado Final: " + estadosFinais[i]);
            }
        System.out.println("-----------------------------------------\n");
        }
        
        // Pedir a quantiade de simbolos do alfabeto da maquina de turing para o reconhecedor
        System.out.println("Digite a quantidade de simbolos do alfabeto: ");
        qtAlfabeto = entrada.nextInt();
        
        entrada.nextLine();
        // Pedir os simbolos do alfabeto
        for (int i = 0; i < qtAlfabeto; i++) {
            System.out.println("Digite o " + (i + 1) + "º simbolo do Alfabeto: ");
            alfabeto[i] = entrada.nextLine();

        }
        
        System.out.print("Alfabeto:");
        
        //Mostrando o Alfabeto
        for (int i = 0; i < qtAlfabeto; i++) {
            System.out.print(alfabeto[i] + ",");
        }
        
        System.out.println("");
        // Pedir quantidade de simbolos do alfabeto aux
        System.out.println("Digite a quantidade de simbolos do Alfabeto Auxiliar: ");
        qtAlfabetoAux = entrada.nextInt();

        System.out.println("--------------------------------------------------\n");
        
        entrada.nextLine();
        for (int i = 0; i < qtAlfabetoAux; i++) {
            System.out.println("Digite o " + (i + 1) + "º simbolo do alfabeto Auxiliar:");
            alfabetoAux[i] = entrada.nextLine();
        }
        System.out.println("---------------------------------------------------\n");

        for (int i = 0; i < qtAlfabetoAux; i++) {
            // Mostrando o alfabeto aux
            System.out.println("Alfabeto Auxiliar:" + alfabetoAux[i]);
        }

        System.out.println("Quantas transições existem: ");
        qtTransicao = entrada.nextInt();

        branco = "B";
        System.out.println("Branco: " + branco);

        inicio = "<";
        System.out.println("Simbolo Inicial: " + inicio);

    }
    
    void separar_string(){
        
        
    }
    
}
