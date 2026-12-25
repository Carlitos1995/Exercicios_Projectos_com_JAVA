/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package fc.webservices;

import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.ejb.Stateless;

/**
 *
 * @author Carlos Augusto Neto
 */
@WebService(serviceName="SalarioWebservice")
@Stateless()
public class SalarioWebservice {

    /*
    *   Web  Service operation
   */
    @WebMethod(operationName = "getSalario")
    public double  getSalario(@WebParam(name = "horas") int horas){
        //TODO write your implementation code here:
        Salario sal = new Salario();
        return sal.getSalario(horas);
    }

    /** This is a sample web service operation */
   


}
