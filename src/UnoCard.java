//Levi Metzger
//Generic Deck

public class UnoCard implements ICard{
    public enum Color {
        RED, BLUE, GREEN, YELLOW, WILD
    }

    public enum Value {
        ZERO, ONE, TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, NINE,
        SKIP, REVERSE, DRAW_TWO, WILD, WILD_DRAW_FOUR
    }

    private Color color;
    private Value value;

    public UnoCard(Color color, Value value){
        this.color = color;
        this.value = value;
    }

    /**
     * Gets a description of the card
     * @return a String containing the color and value of the card
     */

    @Override
    public String display() {
        if(color.equals(Color.WILD)){
            return "" + value;
        }
        return color + " " + value;
    }

    /**
     * Gets the color of the card
     * @return the color of the card
     */

    public Color getColor() {
        return color;
    }

    /**
     * Gets the value of the card
     * @return the value of the card
     */

    public Value getValue() {
        return value;
    }
}
