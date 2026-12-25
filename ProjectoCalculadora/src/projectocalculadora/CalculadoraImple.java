/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projectocalculadora;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 *
 * @author Carlos Augusto Neto
 */
public class CalculadoraImple extends UnicastRemoteObject implements Calculadora{
    
     private static final long serialVersionUID = 1L;
     
     protected CalculadoraImple () throws RemoteException{
          super ();
    }
    
    @Override
    public long add(long a, long b) throws RemoteException {
        return a + b;
    }
    
}
