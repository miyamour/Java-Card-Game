import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;


public class GamePanel extends JPanel {

    private Deck deck;
    private HumanPlayer player;
    private ComputerPlayer computer;

    private String message;
    private boolean gameInProgress;

    
    private JLabel playerCardLabel;
    private JLabel computerCardLabel;
    private JButton playButton, newGameButton;

    
    private final Color TABLE_COLOR = new Color(80, 0, 20);

    public GamePanel() {
        setLayout(null); 
        initPanel();
    }

    private void initPanel() {
        
        player = new HumanPlayer();
        computer = new ComputerPlayer();
        
        
        computerCardLabel = new JLabel();
        computerCardLabel.setBounds(200, 50, 100, 145); 
        add(computerCardLabel);

        playerCardLabel = new JLabel();
        playerCardLabel.setBounds(200, 250, 100, 145); 
        add(playerCardLabel);

        
        ButtonHandler handler = new ButtonHandler();

        playButton = new JButton("Play Round");
        playButton.setBounds(150, 420, 100, 30);
        playButton.addActionListener(handler);
        add(playButton);

        newGameButton = new JButton("New Game");
        newGameButton.setBounds(260, 420, 100, 30);
        newGameButton.addActionListener(handler);
        add(newGameButton);

        doNewGame(); 
    }

    private void doPlayRound() {
        if (!gameInProgress) {
            message = "Click 'New Game' to restart!";
            return;
        }

        if (deck.cardsLeft() < 2) {
            gameInProgress = false;
            message = "Deck is empty! Game Over.";
            determineWinner();
            return;
        }

        Card pCard = deck.dealCard();
        Card cCard = deck.dealCard();

        player.setCard(pCard);
        computer.setCard(cCard);

        
        playerCardLabel.setIcon(pCard.getIcon());
        computerCardLabel.setIcon(cCard.getIcon());

       
        int pVal = pCard.getValue();
        int cVal = cCard.getValue();

        if (pVal > cVal) {
            player.incrementScore(10);
            message = "You won this round!";
        } else if (cVal > pVal) {
            computer.incrementScore(10);
            message = "Computer won this round.";
        } else {
            message = "It's a tie! No points.";
        }

        
        if (deck.cardsLeft() == 0) {
            gameInProgress = false;
            determineWinner();
        }
    }

    private void determineWinner() {
        if (player.getScore() > computer.getScore()) {
            message = "GAME OVER: You Win!";
        } else if (computer.getScore() > player.getScore()) {
            message = "GAME OVER: Computer Wins!";
        } else {
            message = "GAME OVER: It's a Draw!";
        }
        playButton.setEnabled(false);
    }

    private void doNewGame() {
        deck = new Deck(); 
        deck.shuffle();
        
        player.reset();
        computer.reset();
        
       
        playerCardLabel.setIcon(null);
        computerCardLabel.setIcon(null); 
        
        message = "New Game Started! Click Play.";
        gameInProgress = true;
        playButton.setEnabled(true);
        
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        
     
        g.setColor(TABLE_COLOR);
        g.fillRect(0, 0, getWidth(), getHeight());

       
        g.setColor(Color.WHITE); 
        g.setFont(new Font("TimesRoman", Font.BOLD, 16));

       
        g.drawString("Computer Score: " + computer.getScore(), 20, 100);
        g.drawString("(The Opponent)", 20, 120);

        
        g.drawString("Your Score: " + player.getScore(), 20, 300);
        g.drawString("(You)", 20, 320);

        
        g.setColor(Color.YELLOW);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString(message, 150, 480);
        
      
      
    }

    
    private class ButtonHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {
            String command = event.getActionCommand();
            
            if (command.equals("Play Round")) {
                doPlayRound();
                repaint(); 
            } 
            else if (command.equals("New Game")) {
                doNewGame();
                repaint();
            }
        }
    }
}
