package base;

@javax.jws.WebService
public class BaseServiceImpl {

	@javax.jws.WebMethod
    public String echo(String name) {
        return("Echo! " + name + "!");
    }

}
