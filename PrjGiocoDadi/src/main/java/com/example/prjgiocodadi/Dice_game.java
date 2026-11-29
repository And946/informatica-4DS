package com.example.prjgiocodadi;

import java.util.Random;

public class Dice_game {
    private int pl1_score;
    private int draws;
    private int pl2_score;
    private int n_dice_faces;
    private int last_roll_p1;
    private int last_roll_p2;
    private int last_roll_p1_d2;
    private int last_roll_p2_d2;

    public Dice_game() {
        this.pl1_score = 0;
        this.draws = 0;
        this.pl2_score = 0;
        this.n_dice_faces = 6;
    }

    public Dice_game(int n_dice_faces) {
        this.pl1_score = 0;
        this.draws = 0;
        this.pl2_score = 0;
        if (n_dice_faces < 1) {
            throw new IllegalArgumentException("Number of dice faces must be greater than 1");
        }
        this.n_dice_faces = n_dice_faces;
    }

    public int getPl1_score() {
        return pl1_score;
    }

    public int getDraws() {
        return draws;
    }

    public int getPl2_score() {
        return pl2_score;
    }

    public void setPl1_score(int pl1_score) {
        this.pl1_score = pl1_score;
    }

    public void setDraws(int draws) {
        this.draws = draws;
    }

    public void setPl2_score(int pl2_score) {
        this.pl2_score = pl2_score;
    }

    public int getLast_roll_p1() {return last_roll_p1;}

    private void setLast_roll_p1(int last_roll_p1) {this.last_roll_p1 = last_roll_p1;}

    public int getLast_roll_p2() {return last_roll_p2;}

    private void setLast_roll_p2(int last_roll_p2) {this.last_roll_p2 = last_roll_p2;}

    public int getLast_roll_p1_d2() {return last_roll_p1_d2;}

    public int getLast_roll_p2_d2() {return last_roll_p1_d2;}

    private int throw_dice(){
        Random random = new Random();
        int dice = random.nextInt(n_dice_faces);
        return dice+1;
    }

    public void round(int n_dice_throws){
        int pl1 = throw_dice(), pl2 = throw_dice();
        setLast_roll_p1(pl1);
        setLast_roll_p2(pl2);
        if (n_dice_throws > 1){
            last_roll_p1_d2 = throw_dice();
            last_roll_p2_d2 = throw_dice();
            pl1 += last_roll_p1_d2;
            pl2 += last_roll_p2_d2;
        }
        /*for (int i = 0; i < n_dice_throws; i++) {
            pl1 += throw_dice();
            pl2 += throw_dice();
        }*/

        if (pl1 == pl2){
            this.draws++;
        } else if (pl1 > pl2) {
            this.pl1_score++;
        }else {
            this.pl2_score++;
        }
    }

    public void reset_game(){
        this.draws = 0;
        this.pl1_score = 0;
        this.pl2_score = 0;
        this.n_dice_faces = 6;
        this.last_roll_p1 = 0;
        this.last_roll_p2 = 0;
        reset_d2();
    }

    public void reset_d2(){
        this.last_roll_p1_d2 = 0;
        this.last_roll_p2_d2 = 0;
    }
}
