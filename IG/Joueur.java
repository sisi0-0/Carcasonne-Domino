package IG;

import java.util.Scanner;

public class Joueur {
    private String nom;
    private int id;
    private int score;

    public Joueur(String nom, int id){
       //Joueur machine
        this.nom = nom;
        this.score = 0;
        this.id = id;
    }

    public Joueur(int id){
        //Joueur 'humain'
        Scanner sc = new Scanner(System.in);
        this.nom = sc.nextLine();
        this.score = 0;
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public int getId() {
        return id;
    }
    public int getScore() {
    	return this.score;
    }
    public void setScore(int n) {
    	this.score=n;
    }
    public void incrementeScore(int n) {
    	this.score+=n;
    }
}