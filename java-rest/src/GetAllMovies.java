import org.json.JSONArray;
import org.restlet.data.MediaType;
import org.restlet.representation.StringRepresentation;
import org.restlet.resource.Get;
import org.restlet.resource.ServerResource;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class GetAllMovies extends ServerResource {
    @Get
    public StringRepresentation getEndpointResponse() {
        String queryParamValue = getQueryValue("orderByDurationAsc");
        boolean orderByDurationAsc = false;

        if (queryParamValue != null) {
            orderByDurationAsc = Boolean.parseBoolean(queryParamValue);
        }
        MoviesConnector connector = new MoviesConnector();
        ArrayList<Movie> databaseFilms;

        if (orderByDurationAsc){
            databaseFilms = connector.orderByDurationAsc();

        } else {
            databaseFilms = connector.getAll();
        }

        JSONArray resultArray = new JSONArray();
        for (Movie mov : databaseFilms) {
            resultArray.put(mov.toJSONObject());
        }
        connector.closeConnection();

        String jsonString = resultArray.toString();
        StringRepresentation representation = new StringRepresentation(jsonString);
        representation.setMediaType(MediaType.APPLICATION_JSON);
        return representation;
    }
}
