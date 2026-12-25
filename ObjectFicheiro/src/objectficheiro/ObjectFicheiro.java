
package objectficheiro;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;

/**
 *
 * @author hp
 */
public class ObjectFicheiro {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        // ESCREVER NO FICHEIRO
        String [] nome = {"Calili","Carlitos","Carlos"};
        FileOutputStream f = new FileOutputStream ("C:\\Users\\hp\\Documents\\NetBeansProjects\\pastaObject\\object.txt");
        ObjectOutputStream esqO = new ObjectOutputStream(f);
        
        esqO.writeObject(nome);
        esqO.close();
        
        
        //LER OBEJECTO DO FICHEIRO
        FileInputStream f1 = new FileInputStream("C:\\Users\\hp\\Documents\\NetBeansProjects\\pastaObject\\object.txt");
        ObjectInputStream ob = new ObjectInputStream(f1);
        
        String[] nome1 = (String[]) ob.readObject();
        ob.close();
        
        System.out.println(Arrays.toString(nome1));
    }
    
}
