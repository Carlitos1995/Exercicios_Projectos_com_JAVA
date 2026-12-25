
package Codigo;


public class AnalisadorLexico {
    
    
    public String outPut(String n){
        String linha = "";
        for(int i=0; i < n.length(); i++){
            if(n.charAt(i) != '('){
                linha = linha+n.charAt(i);
            }else if(n.charAt(i) == '(')
                if(linha.equals("escreve")){
                     linha = "";
                    for(int j=i+1; j < n.length(); j++){
                        if(n.charAt(j) != '(' || n.charAt(j) != '"' || n.charAt(j) != ')'  || n.charAt(j) != ';'){
                            linha  = linha+n.charAt(j);
                            if(n.charAt(j) == ';')
                                return linha;
                        }
                    }
                }
                  
        }
                
       return "";  
}
    
    public int parteString(String n){
        String linha = "";
        int cont = 0;
        for(int i=0; i<n.length(); i++){
            if(n.charAt(i) != ',' || n.charAt(i) !=';')
                linha = linha+n.charAt(i);
             if(linha.equals("inteiro") || linha.equals("real") ||linha.equals("literal")  ||linha.equals("caracter")){
                 linha = "";
                 for(int j = i+1; j < n.length();j++){
                      if(n.charAt(i) != ',' || n.charAt(i) !=';')
                        linha = linha+n.charAt(i);
                      if(linha != "")
                      for(char c = '0'; c <= 'z'; c++){
                          if(linha.charAt(0) ==  c)
                              cont = cont+1;
                      }
                      if(j == n.length()-1 && n.charAt(n.length()-1)== ';' && cont!=0)
                          return 1;
                 }
                 
             }  
        }
        return 0;
    } 
}
