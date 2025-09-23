import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws ParserConfigurationException, TransformerException, IOException {
        Greeter greeter = new Greeter();
        Dog dog = new Dog();
        SimpleMathDemo demo = new SimpleMathDemo();

        greeter.sayHello();
        dog.bark();
        String miString = greeter.byeWorld();
        System.out.println(miString);
        System.out.println(greeter.sumTwoNumbers());
        System.out.println(demo.calculateResult());
        demo.printMultiplication();
        demo.loop50Times();
        System.out.println();
        demo.printNumber(10);
        demo.printProduct(400, 2);
        demo.printProduct("hola", 2, 5);
        System.out.println("The biggest number is "+ demo.getTheBiggerNumber(30,50,70));
        System.out.println("The smallest number is "+ demo.getTheSmallerValue(30,50,70,40));
        System.out.println(demo.randomNumberBetween(1, 10));
        Person person = new Person("Juan");
        System.out.println(person.greeting());
        Coin coin = new Coin(1);
        System.out.println(coin.flip());
        Mouse mouse = new Mouse(false);
        mouse.clickLeft();
        mouse.clickRightButton();
        TravelStops travelStops = new TravelStops();
        travelStops.printFirstStop();
        travelStops.printSecondStop();
        travelStops.printThirdStop();
        travelStops.showEveryStop();
        travelStops.printFirstStop();
        travelStops.modifyStop(0, "Finisterre");
        travelStops.printFirstStop();
        NewTravelStops newTravelStops = new NewTravelStops();
        newTravelStops.printStop(0);
        newTravelStops.addStop("Netherlands");
        newTravelStops.modifyStop(0, "San Francisco");
        newTravelStops.printStop(0);
        newTravelStops.printStop(3);
        newTravelStops.showAllStops();
        HomeCinemaPreferences prefs = new HomeCinemaPreferences();
        System.out.println(prefs.getUsername());
        System.out.println(prefs.isDarkModePreferred());
        prefs.saveExampleXML();
        CardDistributer cardDistributer = new CardDistributer((short) 2, (short) 6);
        cardDistributer.generateJSON();
    }
}