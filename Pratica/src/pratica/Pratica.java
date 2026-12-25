
package pratica;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author Carlos Augusto Neto
 */
public class Pratica {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Map<String,String> pais = new HashMap<>();
        pais.put("BR","Brasil");
        pais.put("RU","Russia");
        pais.put("IN","India");
        pais.put("RU","China");
        System.out.println(pais);
        
        System.out.println(pais.containsKey("US"));
        System.out.println(pais.containsValue("Brasil"));
        Set<String> keys = pais.keySet();
        
        for (String Key : keys){
            System.out.println(Key +":"+pais);
        
        }
    }
    
}
