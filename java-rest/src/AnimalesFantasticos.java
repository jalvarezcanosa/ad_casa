import org.restlet.data.MediaType;
import org.restlet.representation.StringRepresentation;
import org.restlet.resource.Get;
import org.restlet.resource.ServerResource;

public class AnimalesFantasticos extends ServerResource {

    @Get
    public StringRepresentation getEndpointResponse() {

        Magic magic = new Magic(
                42,
                "Escupe fuego por la boca que derrite cualquier metal"
        );
        Species species = new Species(
                "Draco negro de ojos rojos",
                284,
                true,
                magic
        );
        String jsonString = species.toJSONObject().toString();
        StringRepresentation representation = new StringRepresentation(jsonString);
        representation.setMediaType(MediaType.APPLICATION_JSON);
        return representation;
    }
}
