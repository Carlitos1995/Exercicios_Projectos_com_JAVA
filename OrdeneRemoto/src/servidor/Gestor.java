/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package servidor;

import cliente.Mensageiro;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 *
 * @author Carlos Augusto Neto
 */
public class Gestor extends UnicastRemoteObject implements Mensageiro{
    
    protected Gestor () throws RemoteException{
          super ();
    }
    
    private static final long serialVersionUID = 1L;
    

    @Override
    public String ordene(String nome) throws RemoteException {
        return "ordenando a sequencia"+nome;
    }
    
    
    
       
    public int estabeleceConexao() throws RemoteException {
        int idCliente = 0;
    
        idCliente ++;
        
        try{
         // clienteConectados[idCliente] = [Mensageiro] Naming.lookup("cliente");
        }catch (Exception e){
            System.out.println("Exception"+e.toString());
        }
        return idCliente;
    }
    
    
    public String liberaConexao (int id_Cliente)  throws RemoteException{
        
        //Loop para eliminar o utilizador
        for(int i=0; i<clientesConectados.length; i++){
            if(i == id_Cliente){
                clientesConectados[idCliente] = null;
            }
            idCliente --;
        } 
        return "Conexao eliminada!";
    }

    
    
    
    
    
    
    
    
}
