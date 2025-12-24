//Levi Metzger
//Generic Deck

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("\nTesting the generic deck implementation.");

        // DO NOT change the calls to testDeck.
        testDeck(StandardCardFactory.createFullDeck(), "standard", 5);

        testDeck(UnoCardFactory.createFullDeck(), "Uno", 7);
    }

    private static <T extends ICard> void testDeck(List<T> cardList, String description, int dealSize){
        Deck<T> deck = new Deck<>(cardList, description);
        deck.shuffle();

        List<T> dealtHand = deck.deal(dealSize);
        System.out.print("Starting hand of " + description + " cards: ");

        ArrayList<String> hand = new ArrayList<>();
        for(T card : dealtHand){
            hand.add(card.display());
        }
        System.out.println(String.join(", ", hand));

        System.out.print("Drawing a card from the top of the deck: ");
        T card = deck.draw();
        System.out.println(card.display() + "\n");
    }
}
