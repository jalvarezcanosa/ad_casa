import org.json.JSONObject;

public class Species {
    String name;
    int lifespanYears;
    boolean dangerous;
    Magic magic;

    public Species(String name, int lifespanYears, boolean dangerous, Magic magic) {
        this.name = name;
        this.lifespanYears = lifespanYears;
        this.dangerous = dangerous;
        this.magic = magic;
    }

    public JSONObject toJSONObject() {
        JSONObject jsonResult = new JSONObject();
        jsonResult.put("name", this.name);
        jsonResult.put("lifespanYears", this.lifespanYears);
        jsonResult.put("dangerous", this.dangerous);
        jsonResult.put("magic", this.magic.toJSONObject());
        return jsonResult;
    }
}
