import org.json.JSONObject;
import org.restlet.data.MediaType;
import org.restlet.representation.StringRepresentation;
import org.restlet.resource.Get;
import org.restlet.resource.ServerResource;

public class JSONGetAnotherExample extends ServerResource {

    @Get
    public StringRepresentation getEndpointResponse() {
        JSONObject json = new JSONObject();
        json.put("characterPopularity", 7);
        json.put("characterDescription", "Maggie Simpson es el angelito de la familia Simpson. Por primera vez, su voz fue escuchada en el primer corto emitido 'Good Night'");
        String jsonString = json.toString();
        StringRepresentation representation = new StringRepresentation(jsonString);
        representation.setMediaType(MediaType.APPLICATION_JSON);
        return representation;
    }
}
