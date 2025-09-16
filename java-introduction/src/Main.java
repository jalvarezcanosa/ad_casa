public class Main {
    public static void main(String[] args) {
        Greeter greeter = new Greeter();
        Dog dog = new Dog();
        SimpleMathDemo simpleMathDemo = new SimpleMathDemo();

//        greeter.sayHello();
//        dog.bark();
//        String miString = greeter.byeWorld();
//        System.out.println(miString);
//        System.out.println(greeter.sumTwoNumbers());
//        System.out.println(simpleMathDemo.calculateResult());
//        simpleMathDemo.printMultiplication();
//        simpleMathDemo.loop50Times();
//        System.out.println();
        SimpleMathDemo demo = new SimpleMathDemo();
//        demo.printNumber(10);
//        demo.printProduct(400, 2);
//        demo.printProduct("hola", 2, 5);
        System.out.println("The biggest number is "+ demo.getTheBiggerNumber(30,50,70));
    }
}