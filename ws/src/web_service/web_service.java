
package web_service;
import javax.xml.ws.Endpoint;
import ws.Calculadora;

/**
 *
 * @author Carlos Augusto Neto
 */
public class web_service {
    
     public static void main(String[] args) {
       String url = "http://localhost:8585/";
       Endpoint.publish(url, new Calculadora());
       System.out.println(url); 
    }
    
}
