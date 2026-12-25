/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pagamigo.Controler;

import java.util.ArrayList;
import java.util.List;
import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.ejb.Stateless;
import pagamigo.Model.PagAmigoBD;

/**
 *
 * @author user
 */
@WebService(serviceName = "WSPagamigo")
@Stateless()
public class WSPagamigo {


    /**
     * Web service operation
     */
    @WebMethod(operationName = "listar")
    public List<PagAmigo> listar(@WebParam(name = "conta") String conta) {
        //TODO write your implementation code here:
        PagAmigoBD bd = new PagAmigoBD();
        List<PagAmigo> dados = new ArrayList<>();
        dados.add((PagAmigo) bd.listarConta());
        return dados;
    }
}
