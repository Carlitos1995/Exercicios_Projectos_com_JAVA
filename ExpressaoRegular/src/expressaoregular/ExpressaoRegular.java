/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package expressaoregular;

/**
 *
 * @author Carlos Augusto Neto
 */
public class ExpressaoRegular {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        //metodo_matches();
         //quantificador();
        //modificadores();
        //metacaracteresFronteira();
         agrupadores();
    }
    
    public static void metodo_matches(){
        boolean nome = "Maria".matches("Maria"); 
        System.out.println("Retorno = "+nome); 
    }
    
    public static void quantificador(){
        //Procura 2 dígitos no texto:
          boolean valor = "74".matches("\\d{2}"); 
          System.out.println(valor); 
          
        //procura mais de dois digitos
          valor = "211".matches("\\d{9,}");
          System.out.println(valor);
          
        //procura digitos entre os valores de 2 e 5
          valor = "2121".matches("\\d{2,5}");
          System.out.println(valor);
          
          //procura digito entre 0 e 1 vezes
          valor = "2121".matches(".?");
          System.out.println(valor);
          
          //procura digito entre 0 e mais vezes
          valor = "75411".matches(".*");
          System.out.println(valor);
          
           //procura digito entre 1 e mais vezes
          valor = "".matches(".+");
          System.out.println(valor);
          
          //Cria expressao regular resumida da data
          String data = "02/05/1995";
          valor = data.matches("\\d{2}/\\d{2}/\\d{4}");
          System.out.println("Data: "+valor);
          
          //Cria expressao regular resumida do cep
          String cep = "8545-222";
          valor = cep.matches("\\d{4}-\\d{3}");
          System.out.println("Cep: "+valor);     
    }
    
    public static void modificadores(){
        //Validação de caracteres
        boolean email = "@".matches(".");
        System.out.println("Qualquer caractere: "+email);
        
        boolean numero = numero = "a".matches("\\d");
        System.out.println("possui numero:"+numero);
        
        
        numero = "2".matches("\\d");
        System.out.println("possui numero"+numero);
        
        boolean letrasNumeros = "A2".matches("\\w\\d");
        System.out.println("possui letras e Numeros?:"+letrasNumeros);
        
        boolean espaco = " ".matches("\\s");
        System.out.println("possui espacos?"+espaco);
        
        //ignora letras maiuscula e minusculas
        boolean sobreNome = "Carlitos".matches("(?i)carlitos");
        System.out.println("Retorno ="+sobreNome);
        
        //Exemplos de ocorrencias
        
        //procura a ocorrencia de 1 caractere
        boolean caractere = "E".matches(".");
        System.out.println(caractere);
        
         //procura a ocorrencia de 2 caracteres
        boolean caracteres = "Ab".matches("..");
        System.out.println(caracteres); 
    }
    
    public static void metacaracteresFronteira(){
        
       //começa com a palavra java, continua com qualquer caractere a partirdo . 0 e mais vezes
        boolean palavra = "java322".matches("^java.*");
        System.out.println(palavra);
        
        //Termina com 322
        //O ponto (.) Começa com qualquer caractere e busca 0 ou mais caracteres finalizando com o num 322
        palavra = "java322".matches(".*322$");
        System.out.println(palavra);
        
        //pesquisa se uma palavra existe no texto
         palavra = "Hello World java".matches(".*java.*");
        System.out.println(palavra);
        
        //pesquisa pela palavra Inter ou Grêmio
        boolean time = "Inter".matches("Inter|Gremio");
        System.out.println("Time: "+time);
    
       }
    
    public static void agrupadores(){
        
        //Buscar qualquer letra de a ate z - faz diferença utilizar maiusculas e minusculas
        boolean palavra = "g".matches("[a-z]");
        System.out.println(palavra);
        
        //Verifica se foi escrita em letra maiuscula ou minuscula
        palavra = "Java".matches("[jJ]ava");
        System.out.println(palavra);
        
        //Verifica se caracteres de A ate Z e a ate z 
        palavra = "Sql".matches("[A-Z][a-z]*");
        System.out.println(palavra);
        
        //Nao permite que comece com as letras a e i
        palavra = "Oracle".matches("[^aei]racle");
        System.out.println(palavra);
        
        //verifica se foi digitado o caractere "j" e "s"
        //Retorna false por causa da letra "z" onde queo padrao esperava a letra "S"
         palavra = "Objetoz".matches("Ob[j]eto[s]");
         System.out.println(palavra);
         
         
         //validação de email
         boolean email = "java@teste.com.br".matches("\\w+@\\w+\\.\\w{2,3}\\.\\w{2,3}");
         System.out.println(email);
                 
    }

}