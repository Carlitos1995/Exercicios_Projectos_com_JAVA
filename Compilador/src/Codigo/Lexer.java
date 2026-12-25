
package Codigo;

/**
 *
 * @author nelson
 */
public class Lexer{
    public Token operadorAt(String n){
        AnalisadorLexico a = new AnalisadorLexico();
        if(n.equals("+") | n.equals("-") | n.equals("*") | n.equals("/"))
            return Token.OPERADOR_ARITMETICO;
        
        if(n.equals("\n") | n.equals("\n\n") | n.equals("\b")| n.equals("\b\b") | n.equals("\b\b\b")
                | n.equals("") | n.equals("\n\n\n") | n.equals(" ")| n.equals("  "))
            return Token.ESPACO;
        if(n.equals("verdadeiro") | n.equals("falso"))
            return Token.OPERADOR_BOLEANO;
    
        if(n.equals("&") | n.equals("|"))
            return Token.OPERADOR_LOGICO;
        
         if(n.equals("inicio"))
            return Token.INICIO;
         
          if(n.equals("fimalgoritmo"))
            return Token.FIM;
    
        if(n.equals(">") | n.equals("<") | n.equals("=") | n.equals(">=") | n.equals("<=") )
            return Token.OPERADOR_RELACIONAL;
    
        if(n.equals("leia") | n.equals("mostre") | n.equals("para") | n.equals("enquanto") | n.equals("faca") )
            return Token.PALAVRA;
     
        if(a.parteString(n)== 0)
            return Token.ID;
        
        if(a.parteString(n)== 2)
            return Token.NOME;
        
        if(a.parteString(n)== 3)
            return Token.VIRGULA;
        
        if(a.parteString(n)== 1)
            return Token.CERTO;
       
        if(n.equals("//"))
            return Token.COMENTARIO;
        return null;
    
 }
}
