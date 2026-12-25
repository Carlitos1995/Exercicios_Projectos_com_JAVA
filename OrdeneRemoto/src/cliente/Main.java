/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cliente;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

/**
 *
 * @author Carlos Augusto Neto
 */
public class Main {
    
     public static void main(String[] args) throws NotBoundException, MalformedURLException, RemoteException {
        // TEM COMO FUNÇÃO CAPTURAR O SERVIÇO QUE FOI DISPONIBILIZADO NO SERVIDOR
         Mensageiro gerente = (Mensageiro) Naming.lookup("http://localhost/msg");
         
         System.out.println(gerente.ordene("carlos neto"));
    }
}
