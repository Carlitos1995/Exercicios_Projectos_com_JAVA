
package cn.webservices;

import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.ejb.Stateless;

/**
 *
 * @author Carlos Augusto Neto
 */
@WebService(serviceName = "SalarioWebservice")
@Stateless()
public class SalarioWebservice {
    
        /**
     * Web service operation
     */
    @WebMethod(operationName = "getSalario")
    public double getSalario(@WebParam(name = "horas") int horas) {
        //TODO write your implementation code here:
        Salario sal = new Salario();
        return sal.getSalario(horas);
    }

 
}
