import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Card {
    
    public static final int SPADES = 0;
    public static final int HEARTS = 1;
    public static final int DIAMONDS = 2;
    public static final int CLUBS = 3;

    private final int value;
    private final int suit;  
    private Icon icon;

 
    private static final String[] SUIT_NAMES = {"Spades", "Hearts", "Diamonds", "Clubs"};
    private static final String[] RANK_NAMES = {"", "Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};
    private static final String[] SUIT_CODES = {"s", "h", "d", "c"}; 

    public Card(int value, int suit) {

        if (value < 1 || value > 13) {
            throw new IllegalArgumentException("Invalid card value: " + value);
        }
        if (suit < 0 || suit > 3) {
            throw new IllegalArgumentException("Invalid suit: " + suit);
        }

        this.value = value;
        this.suit = suit;
        loadCardImage();
    }

    private void loadCardImage() {
   
        String fileName = "Cards/" + value + SUIT_CODES[suit] + ".jpg";
        
        java.net.URL imgURL = getClass().getResource(fileName);
        if (imgURL != null) {
            this.icon = new ImageIcon(imgURL);
        } else {
           
            System.err.println("Image not found: " + fileName);
            this.icon = null; 
        }
    }

    public int getValue() {
        return value;
    }

    public int getSuit() {
        return suit;
    }

    public Icon getIcon() {
        return icon;
    }

    @Override
    public String toString() {
 
        return RANK_NAMES[value] + " of " + SUIT_NAMES[suit];
    }
}