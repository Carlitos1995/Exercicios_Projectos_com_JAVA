package base;

import java.net.PasswordAuthentication;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.xml.registry.BulkResponse;
import javax.xml.registry.BusinessLifeCycleManager;
import javax.xml.registry.BusinessQueryManager;
import javax.xml.registry.Connection;
import javax.xml.registry.ConnectionFactory;
import javax.xml.registry.FindQualifier;
import javax.xml.registry.JAXRException;
import javax.xml.registry.JAXRResponse;
import javax.xml.registry.RegistryService;
import javax.xml.registry.infomodel.Organization;
import javax.xml.registry.infomodel.Service;
import javax.xml.registry.infomodel.ServiceBinding;

public class Listener implements ServletContextListener {

	@Override
	public void contextInitialized(ServletContextEvent arg0) {
		try {
			ConnectionFactory connFactory = org.apache.ws.scout.registry.ConnectionFactoryImpl.newInstance();
				
			////////////////////////////////////////////////////////
			// Ligação ao UDDI registry
			////////////////////////////////////////////////////////
			
			// Para uma correcta ligação ao UDDI registry, é necessário definir vários
			// parâmetros (properties), desde a versão do UDDI aos URLs de publicação e pesquisa do registry
			Properties props = new Properties();
			// Localização do ficheiro de configuração da ligação,
			// que deve estar na directoria WEB-INF/classes do .war
			props.setProperty("scout.juddi.client.config.file", "uddi.xml");
			// URL para pesquisas ao UDDI registry
			props.setProperty("javax.xml.registry.queryManagerURL", "http://localhost:8081/juddiv3/services/inquiry");
			// URL para publicar dados no UDDI registry
			props.setProperty("javax.xml.registry.lifeCycleManagerURL", "http://localhost:8081/juddiv3/services/publish");
			// URL do gestor de segurança do UDDI registry
			props.setProperty("javax.xml.registry.securityManagerURL", "http://localhost:8081/juddiv3/services/security");
			// Versão UDDI que o registry usa
			props.setProperty("scout.proxy.uddiVersion", "3.0");
			// Protocolo de transporte usado para invocações ao UDDI registry
			props.setProperty("scout.proxy.transportClass", "org.apache.juddi.v3.client.transport.JAXWSTransport");
			connFactory.setProperties(props);

			// Finalmente, estabelece a ligação ao UDDI registry
			Connection connection = connFactory.createConnection();

			// Define credenciais de autenticação a usar para interacção com o UDDI registry
			// Nota: o jUDDI fornecido para utilização no projecto está configurado 
			// para aceitar qualquer par username/password; no mundo real, não é assim 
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
			// (caso se pretenda registar/alterar informação no UDDI registry)
			BusinessLifeCycleManager businessLifeCycleManager = rs.getBusinessLifeCycleManager();

			
			////////////////////////////////////////////////////////
			// Pesquisa de organização já registada
			////////////////////////////////////////////////////////
			Collection<String> findQualifiers = new ArrayList<String>();
			findQualifiers.add(FindQualifier.SORT_BY_NAME_DESC);

			String organizationName = "A Minha Organização";
			String serviceName = "O Meu Serviço";
			String bindingDescription = "Informação para acesso ao serviço";
			String bindingURL = "http://localhost:8080/base-server/BaseServiceImpl";

			// Pretendemos criar nova organização apenas caso ainda não exista
			// Logo, vamos primeiro pesquisar por organização com nome "MinhaOrganizacao"
			Organization org = null;
			
			Collection<String> namePatterns = new ArrayList<String>();
			namePatterns.add("%"+organizationName+"%");
			// Efectua a pesquisa
			BulkResponse r = businessQueryManager.findOrganizations(findQualifiers, namePatterns, null, null, null, null);
			@SuppressWarnings("unchecked")
			Collection<Organization> orgs = r.getCollection();
			                       
			for (Organization o : orgs) {
				if (o.getName().getValue().equals(organizationName)) {
					// TO DO: Caso a organization/service/serviceBinding
					// já tenham sido registados anteriormente, basta
					// aplicar-lhes as alterações desejadas e registar
					// essas alterações através de 
					// businessLifeCycleManager.saveOrganization
				}
			}

			
			////////////////////////////////////////////////////////
			// Registo de novas entidades/alterações a entidades já
			// existentes no UDDI registry
			////////////////////////////////////////////////////////

			if (org==null) {
				// Não se encontrou a organização já registada, logo vamos criá-la
			    org = businessLifeCycleManager.createOrganization(organizationName);				

			    // Cria serviço
			    Service service = businessLifeCycleManager.createService(serviceName);
			    service.setDescription(businessLifeCycleManager.createInternationalString(serviceName));
			    // Adiciona o serviço à organização
			    org.addService(service);
			    
			    // Cria serviceBinding
			    ServiceBinding serviceBinding = businessLifeCycleManager.createServiceBinding();
			    serviceBinding.setDescription(businessLifeCycleManager.
			            createInternationalString(bindingDescription));
			    serviceBinding.setValidateURI(false);
			    // Aqui define-se o URL do endpoint do Web Service
			    serviceBinding.setAccessURI(bindingURL);				
			    // Adiciona o serviceBinding ao serviço
			    service.addServiceBinding(serviceBinding);			    
			}
			
		    Collection<Organization> orgs2 = new ArrayList<Organization>();
		    orgs2.add(org);
		     
		    // Finalmente, regista a nova organization/service/serviceBinding
		    // (ou as novas alterações) no UDDI registry
		    BulkResponse br = businessLifeCycleManager.saveOrganizations(orgs2);
		     
		    if (br.getStatus() == JAXRResponse.STATUS_SUCCESS)
		            System.out.println("Registo completado com sucesso.");
		    else
		            System.out.println("Erro durante o registo no UDDI.");
		    
		} catch (JAXRException e) {
			System.err.println("Erro ao contactar o UDDI registry.");
			e.printStackTrace();
		}		
	}

	@Override
	public void contextDestroyed(ServletContextEvent arg0) {
		return;
	}

}
