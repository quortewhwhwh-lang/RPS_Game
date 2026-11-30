import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ResultScreen extends JPanel implements ActionListener{
    Main main;
    GameData gameData;

    GridBagConstraints gbc = new GridBagConstraints();

    GameImage rockImage = new GameImage("Rock.png", 250, 160);
    GameImage paperImage = new GameImage("Paper.png", 250, 160);
    GameImage scissorsImage = new GameImage("Scissors.png", 250, 160);

    JLabel scoreBoard;
    JLabel player1Won;
    JLabel player2Won;

    JLabel p1Image;
    JLabel p2Image;
    JLabel message;

    JButton returnToMenu;
    JButton nextRound;
    
    public ResultScreen(Main m, GameData gD){
        main = m;
        gameData = gD;
        setLayout(new GridBagLayout());

        gbc.gridy = 0; // first row

        player1Won = new JLabel(gameData.getP1Name() + " WON!");
        player1Won.setVisible(false);
        gbc.gridx = 0;
        add(player1Won, gbc);

        scoreBoard = new JLabel("0 - 0");
        gbc.gridx = 1;
        add(scoreBoard, gbc);

        player2Won = new JLabel(gameData.getP2Name() + " WON!");
        player2Won.setVisible(false);
        gbc.gridx = 2;
        add(player2Won, gbc);

        //Player 1's pick
        
        gbc.gridy = 1;
        gbc.gridx = 1;
        message = new JLabel("ROCK beats PAPER");
        add(message, gbc);

        //Player 2's pick

        gbc.gridy = 2;
        gbc.gridx = 0;
        returnToMenu = new JButton("Return to Menu");
        returnToMenu.addActionListener(this);
        add(returnToMenu, gbc);

        gbc.gridx = 1;
        nextRound = new JButton("Next Round");
        nextRound.addActionListener(this);
        add(nextRound, gbc);
    }

    public void updateScreen(){
        //DON"T USE ADD USE set image icon like: label.setIcon(newIcon)
        switch(gameData.getP1Pick()){
            case 0 -> addImage(rockImage, 0, 1);
            case 1 -> addImage(scissorsImage, 0, 1);
            case 2 -> addImage(paperImage, 0, 1);
        }
        switch(gameData.getP2Pick()){
            case 0 -> addImage(rockImage, 2, 1);
            case 1 -> addImage(scissorsImage, 2, 1);
            case 2 -> addImage(paperImage, 2, 1);
        }
    }

    public void addImage(GameImage image, int x, int y){
        gbc.gridx = x;
        gbc.gridy = y;
        add(image, gbc);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == returnToMenu){
            if(JOptionPane.showConfirmDialog(this, "Return to Menu? The current game will NOT be saved.") == 0){
                resetGame();
                main.showScreen(main.MENU_SCREEN);
            }
        }
        else if(e.getSource() == nextRound){
            main.showScreen(main.MESSAGE_SCREEN);
        }
    }

    public void resetGame(){
        
    }
}




// use wait() function to add pauses