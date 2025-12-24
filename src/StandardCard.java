//Levi Metzger
//Generic Deck

public class StandardCard implements ICard{
    public enum Suit {
        CLUBS, DIAMONDS, HEARTS, SPADES
    }

    public enum Rank {
        TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT,
        NINE, TEN, JACK, QUEEN, KING, ACE
    }

    private Suit suit;
    private Rank rank;

    public StandardCard(Suit suit, Rank rank){
        this.suit = suit;
        this.rank = rank;
    }

    /**
     * Gets a description of the card
     * @return a String containing the rank and suit of the card
     */

    @Override
    public String display() {
        return rank + " of " + suit;
    }

    /**
     * Gets the suit of the card
     * @return the suit of the card
     */

    public Suit getSuit() {
        return suit;
    }

    /**
     * Gets the rank of the card
     * @return the rank of the card
     */

    public Rank getRank() {
        return rank;
    }
}
