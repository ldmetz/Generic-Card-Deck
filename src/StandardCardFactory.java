//Levi Metzger
//Generic Deck

import java.util.ArrayList;
import java.util.List;

public class StandardCardFactory {

    /**
     * Create a list of StandardCard objects that are found in a standard
     * deck of playing cards.
     * @return a list of StandardCard objects found in a standard deck of playing
     *         cards.
     */

    public static List<StandardCard> createFullDeck() {
        List<StandardCard> cardList = new ArrayList<>();
        for(StandardCard.Suit s : StandardCard.Suit.values()){
            for(StandardCard.Rank r : StandardCard.Rank.values()){
                cardList.add(new StandardCard(s, r));
            }
        } 
        return cardList;
    }
}
