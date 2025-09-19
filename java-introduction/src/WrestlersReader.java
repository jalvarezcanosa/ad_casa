import org.json.JSONArray;
import org.json.JSONTokener;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class WrestlersReader {
    public void printList() throws FileNotFoundException {
        FileReader reader = new FileReader("assets\\wrestlers.json");
        JSONTokener tokener = new JSONTokener(reader);
        JSONArray jsonArray = new JSONArray(tokener);

        for(int i = 0; i < jsonArray.length(); i++) {
            System.out.println(jsonArray.getString(i));
        }
    }
}
