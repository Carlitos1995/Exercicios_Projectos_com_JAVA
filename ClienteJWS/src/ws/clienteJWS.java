package ws;

import java.rmi.RemoteException;

public class clienteJWS {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BanqueServiceProxy proxy= new BanqueServiceProxy ();
		try {
			System.out.println(proxy.conversionEuroDH(90));
			System.out.println(proxy.test());
		} catch (RemoteException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
