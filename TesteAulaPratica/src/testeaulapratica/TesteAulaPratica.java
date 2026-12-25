
package testeaulapratica;

import java.util.Scanner;


public class TesteAulaPratica {

 
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Nome:");
        String n = ler.nextLine();
        System.out.println("Genero:");
        char g = ler.next().charAt(0);
        
        Professor prof = new Professor();
        prof.setNome(n);
        prof.setGenero(g);
        
        
        Disciplina disc = new Disciplina();
        System.out.println("Nome da Disciplina:");
        disc.setNome(ler.next());
        System.out.println("Sigla da Disciplina:");
        disc.setSigla(ler.next());
        prof.setDisciplina(disc);
        
        System.out.println("Dados do Professor:"+prof.toString());
    }
    
}
