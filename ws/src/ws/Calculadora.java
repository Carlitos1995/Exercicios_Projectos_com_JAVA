
package ws;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

/**
 *
 * @author Carlos Augusto Neto
 */
@WebService(serviceName="CalculadoraWS")

public class Calculadora {
    @WebMethod(operationName="soma")
    public double soma(@WebParam(name="numero1")double mt1,@WebParam(name="numero2")double mt2){
        return mt1+mt2;
    }
    
    @WebMethod(operationName="subtracao")
    public double subtracao(@WebParam(name="numero1")double mt1,@WebParam(name="numero2")double mt2){
        return mt1-mt2;
    }
    
    @WebMethod(operationName="multiplicacao")
    public double multiplicacao(@WebParam(name="numero1")double mt1,@WebParam(name="numero2")double mt2){
        return mt1*mt2;
    }
    
    @WebMethod(operationName="divisao")
    public double divisao(@WebParam(name="numero1")double mt1,@WebParam(name="numero2")double mt2){
        return mt1/mt2;
    }

    
    
}
