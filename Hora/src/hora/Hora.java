
package hora;
import java.util.Date;
import java.util.Calendar;
import java.text.DateFormat;
import java.text.SimpleDateFormat;



public class Hora {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Calendar c = Calendar.getInstance();
		//O método " getTime " retorna a data e hora atual como um valor numérico longo 
		Date data = c.getTime();
		//Formata Hora
       DateFormat hora = DateFormat.getTimeInstance();
		System.out.println("Hora formatada: "+hora.format(data));
                
       
       //Data do sistema
       Date d = new Date();
       SimpleDateFormat formatar = new  SimpleDateFormat("dd/MM/YYYY");
       String dataFormatada = formatar.format(data);
       System.out.println("Data formatada:"+dataFormatada);
       
       

        
    }
    
}
