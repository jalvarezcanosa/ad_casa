public class SimpleMathDemo {

    private int firstNumber(){
        return 1379;
    }

    private int secondNumber(){
        return 1831;
    }

    private int thirdNumber(){
        return 1635;
    }

    public int calculateResult(){
        int first = this.firstNumber();
        int second = this.secondNumber();
        int third = this.thirdNumber();
        return first + second + third;
    }

    public void printMultiplication() {
        System.out.println("Los múltiplos de 7 menores que 70 son:");
        for (int i = 0; i < 70; i+=7) {
            System.out.println(i);
        }
    }

    public void loop50Times() {
        for (int i = 0; i < 50; i++) {
            System.out.println("Imprimiendo... " + i);
            if (i == 28) {
                return;
            }
        }
    }

    public void printNumber(int nombreArbitrario){
        System.out.println(nombreArbitrario);
    }

    public void printProduct(int number1, int number2){
        System.out.println(number1 * number2);
    }

}
