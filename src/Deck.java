//Levi Metzger
//Generic Deck

import java.util.*;

public class Deck<E extends ICard> {
    List<E> cardList;
    List<E> originalList;
    String description;

    public Deck(List<E> cardList, String description){
        this.cardList = cardList;
        this.originalList = cardList;
        this.description = description;
    }

    /**
     * Shuffles the list of cards into a random order
     */

    public void shuffle(){
        Collections.shuffle(cardList);
    }

    /**
     * Draws a card from the top of the deck
     * @return the card at the top of the deck
     * @throws NoSuchElementException if the deck has no cards
     */

    public E draw() throws NoSuchElementException{
        if(cardList.size() == 0){
            throw new NoSuchElementException("Error: the deck of cards is empty.");
        }
        return cardList.remove(0);
    }

    /**
     * Deals a list of cards off the top of the deck
     * @param numCards the number of cards to be dealt
     * @return the list of cards dealt
     * @throws IllegalArgumentException if there are fewer than numCards cards in the deck
     */

    public List<E> deal(int numCards) throws IllegalArgumentException{
        if(numCards > cardList.size()){
            throw new IllegalArgumentException("The card deck has fewer than " + numCards + " cards.");
        }
        else{
            List<E> hand = new ArrayList<>(numCards);
            for(int i = 0; i < numCards; i++){
                hand.add(cardList.remove(0));
            }
            return hand;
        }
    }

    /**
     * Resets the deck of cards back to its original state and shuffles it
     */

    public void reset(){
        cardList = originalList;
        this.shuffle();
    }

    /**
     * Gets the number of cards in the deck
     * @return the number of cards in the deck
     */

    public int size(){
        return cardList.size();
    }

    /**
     * Gets the description of the deck
     * @return the description of the deck
     */

    public String getDescription() {
        return description;
    }
}
