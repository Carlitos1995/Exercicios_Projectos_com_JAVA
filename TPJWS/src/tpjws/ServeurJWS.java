
package tpjws;

import javax.xml.ws.Endpoint;
import ws.BanqueService;
/**
 *
 * @author Carlos Augusto Neto
 */
public class ServeurJWS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String url = "http://localhost:8585/";
        Endpoint.publish(url, new BanqueService());
        System.out.println(url); 
    }
    
}
