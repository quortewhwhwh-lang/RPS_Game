import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ResultScreen extends JPanel implements ActionListener{
    Main main;
    GameData gameData;

    GridBagConstraints gbc = new GridBagConstraints();

    GameImage HostRPSImage = new GameImage("Rock.png", 500 * 0.75, 320 * 0.75);
    GameImage OpponentRPSImage = new GameImage("Rock.png", 500 * 0.75, 320 * 0.75);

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

        player1Won = new JLabel();
        Font winnerFont = new Font("Monospaced", Font.BOLD, 30);
        player1Won.setFont(winnerFont);
        player1Won.setVisible(false);
        gbc.gridx = 0;
        add(player1Won, gbc);

        scoreBoard = new JLabel();
        scoreBoard.setFont(new Font("Monospaced", Font.BOLD, 30));
        gbc.gridx = 1;
        add(scoreBoard, gbc);

        player2Won = new JLabel();
        player2Won.setFont(winnerFont);
        player2Won.setVisible(false);
        gbc.gridx = 2;
        add(player2Won, gbc);

        //Player 1's pick
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(HostRPSImage, gbc);
        
        gbc.gridy = 1;
        gbc.gridx = 1;
        message = new JLabel();
        message.setFont(new Font("Monospaced", Font.BOLD, 24));
        add(message, gbc);

        //Player 2's pick
        gbc.gridx = 2;
        gbc.gridy = 1;
        add(OpponentRPSImage, gbc);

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
        player1Won.setVisible(false);
        player2Won.setVisible(false);
        switch(gameData.getP1Pick()){
            case 0 -> HostRPSImage.setImage("Rock.png");
            case 1 -> HostRPSImage.setImage("Paper.png");
            case 2 -> HostRPSImage.setImage("Scissors.png");
        }
        switch(gameData.getP2Pick()){
            case 0 -> OpponentRPSImage.setImage("Rock.png");
            case 1 -> OpponentRPSImage.setImage("Paper.png");
            case 2 -> OpponentRPSImage.setImage("Scissors.png");
        }

        if(gameData.getP1Pick() == gameData.getP2Pick()){
            message.setText("DRAW!");
        } else {
            switch (gameData.getP1Pick()) {
                //You pick ROCK
                case 0 -> {
                    if(gameData.getP2Pick() == gameData.PAPER){
                        showWinner(gameData.OPPONENT);
                        message.setText("PAPER Beats ROCK");
                    } else {
                        showWinner(gameData.HOST);
                        message.setText("ROCK Beats SCISSORS");
                    }
                }
                //You pick PAPER
                case 1 -> {
                    if(gameData.getP2Pick() == gameData.ROCK){
                        showWinner(gameData.HOST);
                        message.setText("PAPER Beats ROCK");
                    } else {
                        showWinner(gameData.OPPONENT);
                        message.setText("SCISSORS Beats PAPER");
                    }
                }
                //You pick SCISSOR
                case 2 -> {
                    if(gameData.getP2Pick() == gameData.ROCK){
                        showWinner(gameData.OPPONENT);
                        message.setText("ROCK Beats SCISSORS");
                    } else {
                        showWinner(gameData.HOST);
                        message.setText("SCISSORS Beats PAPER");
                    }
                }
            }
        }

        scoreBoard.setText(gameData.getScore(gameData.HOST) + " - " + gameData.getScore(gameData.OPPONENT));
    }

    public void showWinner(int player){
        if(player == gameData.HOST){
            player1Won.setText(gameData.getP1Name() + " WON!");
            player1Won.setVisible(true);
        } else {
            player2Won.setText(gameData.getP2Name() + " WON!");
            player2Won.setVisible(true);
        }
        gameData.incrementScore(player);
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
// Add animation before showing the result
// Sound effects