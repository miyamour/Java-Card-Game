public abstract class Player {
    protected String name;
    protected int score;
    protected Card currentCard; 

    public Player(String name) {
        this.name = name;
        this.score = 0;
    }

    public void setCard(Card c) {
        this.currentCard = c;
    }

    public Card getCard() {
        return currentCard;
    }

    public void incrementScore(int points) {
        score += points;
    }

    public int getScore() {
        return score;
    }

    public void reset() {
        score = 0;
        currentCard = null;
    }
}
