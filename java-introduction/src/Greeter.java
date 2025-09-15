public class Greeter {
    public void sayHello() {
        System.out.println("Hello world!");
    }

    public String byeWorld(){
        return "Bye!";
    }

    private int firstNumber() {
        return 42;
    }

    private int secondNumber(){
        return 35;
    }

    public int sumTwoNumbers() {
        int first = this.firstNumber();
        int second = this.secondNumber();
        return first + second;
    }



}
