import java.net.PasswordAuthentication;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.registry.BulkResponse;
import javax.xml.registry.BusinessLifeCycleManager;
import javax.xml.registry.BusinessQueryManager;
import javax.xml.registry.Connection;
import javax.xml.registry.ConnectionFactory;
import javax.xml.registry.JAXRException;
import javax.xml.registry.JAXRResponse;
import javax.xml.registry.RegistryService;
import javax.xml.registry.infomodel.Organization;
import javax.xml.registry.infomodel.Service;
import javax.xml.registry.infomodel.ServiceBinding;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author MariaLucinda
 */
public class Estudantes {
    
   
    
   static BusinessLifeCycleManager businessLifeCycleManager;
    
   //class conecta juddi
   public static void conectar(){
      try {
        ConnectionFactory connFactory = org.apache.ws.scout.registry.ConnectionFactoryImpl.newInstance();

        // Para uma correcta ligaÃ§Ã£o ao UDDI registry, Ã© necessÃ¡rio definir vÃ¡rios
        // parÃ¢metros (properties), desde a versÃ£o do UDDI aos URLs de publicaÃ§Ã£o e pesquisa do registry
        Properties props = new Properties();
        // LocalizaÃ§Ã£o do ficheiro de configuraÃ§Ã£o da ligaÃ§Ã£o,
        // que deve estar na directoria WEB-INF/classes do .war
        props.setProperty("scout.juddi.client.config.file", "uddi.xml");
        // URL para pesquisas ao UDDI registry
        props.setProperty("javax.xml.registry.queryManagerURL", "http://localhost:8080/juddiv3/services/inquiry");
        // URL para publicar dados no UDDI registry
        props.setProperty("javax.xml.registry.lifeCycleManagerURL", "http://localhost:8080/juddiv3/services/publish");
        // URL do gestor de seguranÃ§a do UDDI registry
        props.setProperty("javax.xml.registry.securityManagerURL", "http://localhost:8080/juddiv3/services/security");
        // VersÃ£o UDDI que o registry usa
        props.setProperty("scout.proxy.uddiVersion", "3.0");
        // Protocolo de transporte usado para invocaÃ§Ãµes ao UDDI registry
        props.setProperty("scout.proxy.transportClass", "org.apache.juddi.v3.client.transport.JAXWSTransport");
        connFactory.setProperties(props);
 
        // Finalmente, estabelece a ligaÃ§Ã£o ao UDDI registry
        Connection connection = connFactory.createConnection();
 
        // Define credenciais de autenticaÃ§Ã£o a usar para interacÃ§Ã£o com o UDDI registry
        // Nota: o jUDDI fornecido para utilizaÃ§Ã£o no projecto estÃ¡ configurado
        // para aceitar qualquer par username/password; no mundo real, nÃ£o Ã© assim
        PasswordAuthentication passwdAuth = new PasswordAuthentication("username", "password".toCharArray());  
        Set<PasswordAuthentication> creds = new HashSet<PasswordAuthentication>();  
        creds.add(passwdAuth);
        connection.setCredentials(creds);
 
        // Obter objecto RegistryService
        RegistryService rs = connection.getRegistryService();
 
        // Obter objecto QueryManager da JAXR Business API
        // (caso se pretenda fazer pesquisas)
        BusinessQueryManager businessQueryManager = rs.getBusinessQueryManager();
        // Obter objecto BusinessLifeCycleManager da JAXR Business API
        // (caso se pretenda registar/alterar informaÃ§Ã£o no UDDI registry)
         businessLifeCycleManager = rs.getBusinessLifeCycleManager();
  System.err.println("Sucesso");
} catch (JAXRException e) {
        System.err.println("Erro ao contactar o UDDI registry.");
        e.printStackTrace();
}
}
   
   //Regista servico juddi
   public static void registar() throws JAXRException{
       
       // Cria nova OrganizaÃ§Ã£o (em memÃ³ria, ainda nÃ£o registada no UDDI) 
Organization org = businessLifeCycleManager.createOrganization("LOTUS_01");//LOTUS_NEUTRINO
 
Service service = businessLifeCycleManager.createService("estudantes1");
service.setDescription(businessLifeCycleManager.createInternationalString("Estudantes_2"));
 
// Cria serviceBinding
ServiceBinding serviceBinding = businessLifeCycleManager.createServiceBinding();
serviceBinding.setDescription(businessLifeCycleManager.
        createInternationalString("Informacao para o gerir estudantes"));
serviceBinding.setValidateURI(false);
// enderco da outra maquina
//serviceBinding.setAccessURI("http://localhost:8080/lotus_neutrino/server.php?wsdl");
serviceBinding.setAccessURI("http://localhost:8080/WSPagamigo/WSPagamigo?wsdl");//
 
// Adiciona o serviceBinding ao serviÃ§o
service.addServiceBinding(serviceBinding);
 
// Adiciona o serviÃ§o Ã  organizaÃ§Ã£o
org.addService(service);
 
Collection<Organization> orgs = new ArrayList<Organization>();
orgs.add(org);
 
// Finalmente, regista a organizaÃ§Ã£o e serviÃ§o no UDDI registry
BulkResponse br = businessLifeCycleManager.saveOrganizations(orgs);
 
if (br.getStatus() == JAXRResponse.STATUS_SUCCESS) {
        System.out.println("Novo servico Registado....");
}
else
        System.out.println("Error when saving the organization to the registry provider.");
   }
   
   
    public static  void main( String[]args){
        conectar();
       try {
           registar();
       } catch (JAXRException ex) {
           Logger.getLogger(juddi.class.getName()).log(Level.SEVERE, null, ex);
       }
        
        
    }
}
