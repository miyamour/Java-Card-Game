import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {

 
    private List<Card> cards;

    public Deck() {
        cards = new ArrayList<>();
        initializeDeck();
    }

    private void initializeDeck() {
        cards.clear();
        
        for (int suit = 0; suit <= 3; suit++) {
            for (int value = 1; value <= 13; value++) {
                cards.add(new Card(value, suit));
            }
        }
    }

    public void shuffle() {
        
        Collections.shuffle(cards);
    }

    public Card dealCard() {
        if (cards.isEmpty()) {
            throw new IllegalStateException("Deck is empty!");
        }
        
        return cards.remove(0);
    }

    public int cardsLeft() {
        return cards.size();
    }
    
 
    public boolean isEmpty() {
        return cards.isEmpty();
    }
}
