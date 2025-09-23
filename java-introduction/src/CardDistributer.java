import org.json.JSONObject;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class CardDistributer {
    private short players;
    private short cards;
    private ArrayList<String> arrayCards = new ArrayList<>();

    public void crearBaraja() {
        String[] palos = {"O", "C", "E", "B"};
        String[] figuras = {"S", "C", "R"};

        for (String palo : palos) {
            for (int i = 1; i <= 7; i++) {
                arrayCards.add(palo + i);
            }
        }

        for (String palo : palos) {
            for (String figura : figuras) {
                arrayCards.add(palo + figura);
            }
        }
    }

    public CardDistributer(short players, short cards) {
        this.players = players;
        this.cards = cards;

        if (players <= 0 || players > 3){
            throw new RuntimeException();
        }
        if (cards <= 0 || cards > 10){
            throw new RuntimeException();
        }

        crearBaraja();
        Collections.shuffle(arrayCards);
    }

    public void generateJSON() throws IOException {
        JSONObject jsonObject = new JSONObject();

        int index = 0;
        for (int i = 0; i < players; i++) {
            ArrayList<String> hand = new ArrayList<>();
            for (int j = 0; j < cards; j++) {
                hand.add(arrayCards.get(index));
                index++;
            }
            jsonObject.put("player" + (i + 1), hand );
            
        }

        FileWriter writer = new FileWriter("assets\\cards.json");
        jsonObject.write(writer, 2, 0);
        writer.flush();
        writer.close();
    }
}
