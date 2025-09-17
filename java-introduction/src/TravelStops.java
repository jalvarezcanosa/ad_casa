public class TravelStops {
    private String[] stops;

    public TravelStops() {
        this.stops = new String[] {
                "Tokyo",
                "Frankfurt",
                "Ciudad del Cabo"
        };


    }
    public void printFirstStop() {
        System.out.println(this.stops[0]);
    }

    public void printSecondStop() {
        System.out.println(this.stops[1]);
    }

    public void printThirdStop() {
        System.out.println(this.stops[2]);
    }

    public void printStop(int position) {
        System.out.println(this.stops[position]);
    }

    public void showEveryStop(){
        for (int i = 0; i < this.stops.length; i++){
            System.out.println(this.stops[i]);
        }
    }

    public void modifyStop(int i, String nuevo) {
        this.stops[i]= nuevo;
    }

}
