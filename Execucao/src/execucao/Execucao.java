
package execucao;

import java.util.HashMap;
import java.util.Map;
import Interfaces_MT.Interface_1;
import javax.swing.JTable;
/**
 *
 * @author WELMAR
 */
public class Execucao {
    
    public  String [] FITAQ;  //Fita de Quintupla
    public  char [] FITAs;    //Fta de sentenca
    public String[] FITAmap;    //Fita de acordo o que foi add no HashMap
    public  String palavra;
    
    Estado oEstado=new Estado();
    Peso oPeso= new Peso();
    Transicao oTransicao=new Transicao();
    
    public Execucao() {
    }
    
    
    public static Map<String,String>linhaQ=new HashMap<>();

    
    
//Metodo que retira o primeiro e ultimo elemento, reparti por intermedio
//de ponto e virgula e add num vector.

public void metodo1(String texto,String[] fita){
	fita=texto.split(";");
	String a = null;
	for(int i=0;i<fita.length;i++){
	  a=fita[i];
          fita[i]=a.substring(1, a.length() - 1);
	}				
}

//Metodo que reparte em por intermedio de Virgula, add num vetor temporario
//e de seguida add no HashMa
public void metodo2(String[] fita){
    String [] fitaQ;
    for(int i=0;i<fita.length;i++){
            fitaQ=fita[i].split(",");
            linhaQ.put(""+fitaQ[0]+","+fitaQ[1],""+fitaQ[2]+","+fitaQ[3]+","+fitaQ[4]);
	}				  
}
//Verificar se existe Texto
public boolean exTexto(String texto){
    
    if(texto.length()==0){
        return false;
    }else{
        return true;
    }
}  
//Metodo que forma vetor de uma Texto por intermedio de virgula
public String geraId(String fita){
    String[] Fitam;
    Fitam=fita.split(",");    
    String id = Fitam[0]+","+Fitam[1];
  
    return id;
}

//Inicializa FITA 
public  void iniciaFITAs(String sentenca ,char [] fita){
    fita=sentenca.toCharArray();
}

//Adiciona a Sentenca na FITAs
 public  void addSentenca(String sentenca, JTable tabela, char [] fita){
     fita=sentenca.toCharArray();
     for(int i=0;i<sentenca.length();i++){
            fita[i]=sentenca.charAt(i);
        }        
        for(int i=0;i< fita.length;i++){
            tabela.setValueAt(fita[i],0,i);
        }
        
 }    
 
 //Metodo que adiciona os conteudos de cada linha da Quintupla  na respectiva variavel
 
 public void gerarQ(String palavra){
     String[] fitaA;
     
     fitaA=palavra.split(",");
     oPeso.seteActual(fitaA[0]);
     oPeso.setsLeitura(fitaA[1]);
     oPeso.setsEscrita(fitaA[2]); 
     oPeso.seteProximo(fitaA[4]);
     oTransicao.setOrigem(fitaA[0]);
     oTransicao.setDestino(fitaA[4]);
 }
 
 //Metodo para add na FITA em uma determinada linha e coluna
 
    public static void main(String[] args) { 
       
        //oExecucao.palavra="<q0,1,0,->,q1>;<q1,2,0,->,q1>;<q2,1,0,->,q0>;";
        
        //oExecucao.metodo1(palavra);
        //oExecucao.metodo2(FITAQ);
        //System.out.println(""+linhaQ.get("q0,1"));
    
    }
    
}
