//Levi Metzger
//Generic Deck

import java.util.ArrayList;
import java.util.List;

public class UnoCardFactory {

    /**
     * Create a list of UnoCard objects that are found in an Uno deck.
     * @return a list of UnoCard objects found in an Uno deck.
     */

    public static List<UnoCard> createFullDeck() {
        List<UnoCard> cardList = new ArrayList<>();
        UnoCard.Color[] colors = UnoCard.Color.values();
        UnoCard.Value[] values = UnoCard.Value.values();

        for(int i = 0; i < 4; i++){ //iterate through the colors
            cardList.add(new UnoCard(colors[i], UnoCard.Value.ZERO)); // add one zero per color
            for(int j = 1; j < 13; j++){ //add two each of 1-9 plus skip, reverse, and draw two
                for(int x = 0; x < 2; x++){
                    cardList.add(new UnoCard(colors[i], values[j]));
                }
            }
        }

        for(int i = 0; i < 4; i++){ //add four each of the wilds
            cardList.add(new UnoCard(UnoCard.Color.WILD, UnoCard.Value.WILD));
            cardList.add(new UnoCard(UnoCard.Color.WILD, UnoCard.Value.WILD_DRAW_FOUR));
        }

        return cardList;
    }
}
