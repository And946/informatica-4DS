package com.example.prjgiocodadi;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.paint.Paint;

import java.util.Objects;
import java.util.Random;


public class HelloController {
    Dice_game diceGame = new Dice_game();
    int n_dice = 1;

    @FXML
    private Label playerScore;
    @FXML
    private Label draws;
    @FXML
    private Label computerScore;
    @FXML
    private Label playerLastScore;
    @FXML
    private Label computerLastScore;
    @FXML
    private Label Start;
    @FXML
    private ImageView PlayerDice1;
    @FXML
    private ImageView PlayerDice2;
    @FXML
    private ImageView ComputerDice1;
    @FXML
    private ImageView ComputerDice2;
    @FXML
    private Button OneDie;
    @FXML
    private Button TwoDice;

    private Image[] playerDiceImages = new Image[6];
    private Image[] computerDiceImages = new Image[6];
    private String ACTIVE_STYLE = "-fx-background-color: #0078D7; -fx-text-fill: white; -fx-background-radius: 16px; -fx-font-weight: bold; -fx-cursor: hand;";
    private String INACTIVE_STYLE = "-fx-background-color: #FFFFFF; -fx-text-fill: #1E293B; -fx-background-radius: 16px; -fx-font-weight: bold; -fx-cursor: hand;";

    @FXML
    public void initialize() {
        for (int i = 0; i < 6; i++) {
            playerDiceImages[i] = new Image(
                    Objects.requireNonNull(getClass().getResourceAsStream("/images/p" + (i + 1) + ".png"))
            );
            computerDiceImages[i] = new Image(
                    Objects.requireNonNull(getClass().getResourceAsStream("/images/c" + (i + 1) + ".png"))
            );
        }
        PlayerDice1.setImage(playerDiceImages[0]);
        ComputerDice1.setImage(computerDiceImages[0]);
        PlayerDice2.setImage(playerDiceImages[0]);
        ComputerDice2.setImage(computerDiceImages[0]);
    }

    @FXML
    protected void buttonOneDie(){
        n_dice = 1;
        PlayerDice2.setVisible(false);
        PlayerDice2.setManaged(false);
        ComputerDice2.setVisible(false);
        ComputerDice2.setManaged(false);
        diceGame.reset_d2();
        OneDie.setStyle(ACTIVE_STYLE);
        TwoDice.setStyle(INACTIVE_STYLE);
    }

    @FXML
    protected void buttonTwoDice(){
        n_dice = 2;
        OneDie.setStyle(INACTIVE_STYLE);
        TwoDice.setStyle(ACTIVE_STYLE);
    }
    @FXML
    protected void buttonRoll(ActionEvent event) {
        diceGame.round(n_dice);
        playerScore.setText(String.valueOf(diceGame.getPl1_score()));
        draws.setText(String.valueOf(diceGame.getDraws()));
        computerScore.setText(String.valueOf(diceGame.getPl2_score()));
        playerLastScore.setText(String.valueOf(diceGame.getLast_roll_p1()+diceGame.getLast_roll_p1_d2()));
        computerLastScore.setText(String.valueOf(diceGame.getLast_roll_p2()+diceGame.getLast_roll_p2_d2()));
        if (diceGame.getLast_roll_p1() == diceGame.getLast_roll_p2()){
            Start.setText("Draw");
            Start.setTextFill(Paint.valueOf("#8E8E93"));
        }else if (diceGame.getLast_roll_p1() > diceGame.getLast_roll_p2()){
            Start.setText("You win");
            Start.setTextFill(Paint.valueOf("#3B82F6"));
        }else{
            Start.setText("Computer wins");
            Start.setTextFill(Paint.valueOf("#EF4444"));
        }

        PlayerDice1.setImage(playerDiceImages[diceGame.getLast_roll_p1()-1]);
        ComputerDice1.setImage(computerDiceImages[diceGame.getLast_roll_p2()-1]);
        if (n_dice == 2){
            PlayerDice2.setImage(playerDiceImages[diceGame.getLast_roll_p1_d2()-1]);
            ComputerDice2.setImage(computerDiceImages[diceGame.getLast_roll_p2_d2()-1]);
            PlayerDice2.setVisible(true);
            PlayerDice2.setManaged(true);
            ComputerDice2.setVisible(true);
            ComputerDice2.setManaged(true);
        }
    }

    @FXML
    protected void buttonReset(ActionEvent event) {
        diceGame.reset_game();
        playerScore.setText(String.valueOf(diceGame.getPl1_score()));
        draws.setText(String.valueOf(diceGame.getDraws()));
        computerScore.setText(String.valueOf(diceGame.getPl2_score()));
        playerLastScore.setText(String.valueOf(""));
        computerLastScore.setText(String.valueOf(""));
    }
}
