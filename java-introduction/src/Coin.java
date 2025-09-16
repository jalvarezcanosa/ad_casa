public class Coin {
    private int reward;

    public Coin(int reward) {
        this.reward = reward;
        if (reward <= 0){
            throw new RuntimeException("Recompensa no válida");
        }
    }

    public String flip() {
        String response1 = "Has tirado al aire la moneda y ha salido cruz. Perdiste";
        String response2 = "Has tirado al aire la moneda y ha salido cara. Has ganado " + reward + " euros";
        int resultado = (int) (Math.random() * 2);

        if (resultado == 0){
            return response1;
        }else {
            return response2;
        }
    }
}
