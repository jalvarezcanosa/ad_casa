import java.util.ArrayList;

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

    public void printProduct(int num1, int num2){
        System.out.println(num1 * num2);
    }

    public void printProduct(String var, int num1, int num2){
        System.out.println("Un saludo," + " " + var);
        System.out.println("Este es el producto de tus dos valores:");
        System.out.println(num1 * num2);
    }

    public int getTheBiggerNumber(int num1, int num2, int num3){
        int biggerNum = num1;
        if (num2 > biggerNum){
            biggerNum = num2;
        }
        if (num3 > biggerNum) {
            biggerNum = num3;
        }

        return biggerNum;
    }

    public int getTheSmallerValue(int num1, int num2, int num3, int num4){
        int smallerNum = num1;
        if (num2 < smallerNum) {
            smallerNum = num2;
        }
        if (num3 < smallerNum) {
            smallerNum = num3;
        }
        if (num4 < smallerNum) {
            smallerNum = num4;
        }

        return smallerNum;

    }

    public int randomNumberBetween(int min, int max){

        if(min >= max){
            return 0;
        }

        ArrayList<Integer> lista = new ArrayList<>();

        for (int i = min; i < max; i++){
            lista.add(i);
        }

        int randomNumber = (int) (Math.random() * lista.size());

        return lista.get(randomNumber);
    }

}
