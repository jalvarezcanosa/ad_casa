import org.restlet.Component;
import org.restlet.data.Protocol;
import org.restlet.resource.Get;
import org.restlet.resource.ServerResource;
import org.restlet.routing.VirtualHost;

public class AnotherGetExample extends ServerResource {

    @Get
    public String toString() {
        return "Otro mensaje distinto";
    }

}
