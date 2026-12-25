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
 * @author Pastorado de Bereia
 */
@WebService(serviceName = "SalarioWebService")
@Stateless()
public class SalarioWebService {

    /**
     * Web service operation
     */
    @WebMethod(operationName = "getSalario")
    public double getSalario(@WebParam(name = "horas") int horas) {
        //TODO write your implementation code here:
        Salario sal = new Salario();
        return sal.getSalario(horas);
    }

    /**
     * This is a sample web service operation
     */
    /*@WebMethod(operationName = "hello")
    public String hello(@WebParam(name = "name") String txt) {
        return "Hello " + txt + " !";
    }*/
    
}
