import java.util.ArrayList;

public class NewTravelStops {
    private ArrayList<String> newStops = new ArrayList<>();

    public NewTravelStops() {
        this.newStops.add("Kyoto");
        this.newStops.add("Singapur");
        this.newStops.add("Sydney");
    }

    public void printStop(int index){
        System.out.println(this.newStops.get(index));
    }

    public void modifyStop(int index, String modValue){
        this.newStops.set(index, modValue);
    }

    public void addStop(String newValue){
        this.newStops.add(newValue);
    }

    public void showAllStops(){
        for(String newStop : newStops){
            System.out.println(newStop);
        }
    }
}
