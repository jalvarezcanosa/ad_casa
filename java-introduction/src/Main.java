public class Main {
    public static void main(String[] args) {
        Greeter greeter = new Greeter();
        Dog dog = new Dog();
        SimpleMathDemo simpleMathDemo = new SimpleMathDemo();

        greeter.sayHello();
        dog.bark();
        String miString = greeter.byeWorld();
        System.out.println(miString);
        System.out.println(greeter.sumTwoNumbers());
        System.out.println(simpleMathDemo.calculateResult());
        System.out.println();
    }
}