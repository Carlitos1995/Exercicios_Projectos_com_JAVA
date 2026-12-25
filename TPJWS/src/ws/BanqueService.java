
package ws;


import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

import java.util.ArrayList;
import java.util.List;



/**
 *
 * @author Carlos Augusto Neto
 */
@WebService(serviceName="BanqueWS")
public class BanqueService {
    @WebMethod(operationName="ConversionEuroDH")
    public double conversion(@WebParam(name="montant")double mt){
        return mt*11.3;
    }
    @WebMethod
    public String test(){
        return "Test";
    } 
    @WebMethod
    public Compte consulterCompte(@WebParam(name="code")int code) {
    	return new Compte(1, Math.random()*8000);	
    }
    @WebMethod
    public List<Compte> listComptes(){
    	List<Compte> cptes=new ArrayList<Compte>();
    	cptes.add(new Compte(1, Math.random()*8000));
    	cptes.add(new Compte(2, Math.random()*8000));
    	cptes.add(new Compte(3, Math.random()*8000));
    	return cptes;
    	
    	
    }
    
    
    
}
