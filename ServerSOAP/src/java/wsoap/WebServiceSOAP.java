/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package wsoap;

import java.util.ArrayList;
import java.util.List;
import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.ejb.Stateless;
import javax.jws.WebParam;

/**
 *
 * @author oliveira
 */
@WebService(serviceName = "WebServiceSOAP")
@Stateless()
public class WebServiceSOAP {

    /**
     * This is a sample web service operation
     * @return 
     */
    @WebMethod(operationName = "listarTodos")
    public List<Veiculo> listarTodos() {
        Veiculo v1 = new Veiculo();
        v1.setCodigo(1);
        v1.setPlaca("PLACA1");
        v1.setCapacidade(10.5);
        
        Veiculo v2 = new Veiculo();
        v2.setCodigo(2);
        v2.setPlaca("PLACA2");
        v2.setCapacidade(30.5);
        
        List<Veiculo> ls = new ArrayList<>();
        ls.add(v1);
        ls.add(v2);
        
        return ls;
    }

    /**
     * Web service operation
     * @param codigo
     * @return 
     * @throws java.lang.Exception 
     */
    @WebMethod(operationName = "retornaPorCodigo")
    public Veiculo retornaPorCodigo(@WebParam(name = "codigo") Integer codigo) throws Exception{
        Veiculo v1 = new Veiculo();
        v1.setCodigo(1);
        v1.setPlaca("PLACA1");
        v1.setCapacidade(10.5);
        
        Veiculo v2 = new Veiculo();
        v2.setCodigo(2);
        v2.setPlaca("PLACA2");
        v2.setCapacidade(30.5);

        if(v1.getCodigo() == codigo)
            return v1;
        else if (v2.getCodigo() == codigo)
            return v2;
        else
            return null;
    }
}
