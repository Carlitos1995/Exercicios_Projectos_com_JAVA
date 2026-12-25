
package fc.webservices;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the fc.webservices package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _GetSalario_QNAME = new QName("http://webservices.fc/", "getSalario");
    private final static QName _GetSalarioResponse_QNAME = new QName("http://webservices.fc/", "getSalarioResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: fc.webservices
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link GetSalario }
     * 
     */
    public GetSalario createGetSalario() {
        return new GetSalario();
    }

    /**
     * Create an instance of {@link GetSalarioResponse }
     * 
     */
    public GetSalarioResponse createGetSalarioResponse() {
        return new GetSalarioResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetSalario }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://webservices.fc/", name = "getSalario")
    public JAXBElement<GetSalario> createGetSalario(GetSalario value) {
        return new JAXBElement<GetSalario>(_GetSalario_QNAME, GetSalario.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetSalarioResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://webservices.fc/", name = "getSalarioResponse")
    public JAXBElement<GetSalarioResponse> createGetSalarioResponse(GetSalarioResponse value) {
        return new JAXBElement<GetSalarioResponse>(_GetSalarioResponse_QNAME, GetSalarioResponse.class, null, value);
    }

}
