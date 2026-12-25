/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package servidor;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.RemoteException;

/**
 *
 * @author Carlos Augusto Neto
 */
public class Main {
    
    public static void main(String[] args) throws RemoteException, MalformedURLException {
        // VAI DISPONIBILIZAR O NOSSO OBJECTO DE ESTUDO
        Gestor gestor = new Gestor ();
        Naming.rebind("http://localhost/msg", gestor);
    }
    
}
