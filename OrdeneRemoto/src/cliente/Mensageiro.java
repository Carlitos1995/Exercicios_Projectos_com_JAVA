/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cliente;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 *
 * @author Carlos Augusto Neto
 */
public interface Mensageiro extends Remote{
    //AQUI DECLAMOS M[ETODOS QUE SERÃO UTILIZADOS PELO O CLIENTE, MAS SUA IMPLEMENTAÇÃO ESTÁ NO OBJECTO DO SERVIDOR
    public String ordene(String nome) throws RemoteException;
}
