package IG;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

import Carcasonne.Paysage.*;


public class Tuile<T>extends JLabel {
	private ImageIcon image;
	private BufferedImage rotate;
	//tableau de description
	private T [][]tab=(T[][])new Object[5][5];
	public Tuile(String path,String descrip,T [][] t) throws IOException {
		rotate=ImageIO.read(new File(path));
		image=new ImageIcon(rotate);
		this.setIcon(image);
		//
		for(int i=0;i<5;i++) {
			for(int j=0;j<5;j++) {
				tab[i][j]=t[i][j];
			}
		}
		this.setSize(this.rotate.getWidth(),this.rotate.getHeight());
	}
	private BufferedImage rotationAux(BufferedImage img,char dir) {
    	double radian=0;
    	if(dir=='r') {
    		radian=Math.toRadians(90);
    	}else {
    		radian=Math.toRadians(-90);
    	}
    	// Getting Dimensions of image
        int width = img.getWidth();
        int height = img.getHeight();
 
        // Creating a new buffered image
        BufferedImage newImage = new BufferedImage(
            img.getWidth(), img.getHeight(), img.getType());
 
        // creating Graphics in buffered image
        Graphics2D g2 = newImage.createGraphics();
 
        // Rotating image by degrees using toradians()
        // method
        // and setting new dimension t it
        g2.rotate(radian, width / 2,
                  height / 2);
        g2.drawImage(img, null, 0, 0);
        
        return newImage;

    }
    public void rotationLeft() {
    	this.rotate=rotationAux(rotate,'l');
    	this.image=new ImageIcon(rotate);
    	this.tabtournerGauche();
    	this.setIcon(image);

    }
    public void rotationRight() {
    	this.rotate=rotationAux(rotate,'r');
    	this.image=new ImageIcon(rotate);
    	this.tabtournerDroite();
    	this.setIcon(image);
    }

	public void tabtournerGauche() {
		@SuppressWarnings("unchecked")
		T[]tmp=(T[])new Object[5];
		// on sauvegarde  la côté haut dans un autre tableau
		for(int i=0;i<5;i++) {
			tmp[i]=tab[0][i];
		}
		// on échange les valeurs du tab. tmp avec la côté gauche
		// puis on echange la dernier element de coté gauche avec son premier élement
		T c;
		for(int i=0;i<5;i++) {  //coté gauche
		    c=tab[i][0];
			tab[i][0]=tmp[i];
			tmp[i]=c;
		}
		c=tab[3][0];
		tab[3][0]=tab[1][0];
		tab[1][0]=c;
		for(int i=0;i<5;i++) { //coté bas
			c=tab[4][i];
			tab[4][i]=tmp[i];
			tmp[i]=c;
		}
		for(int i=0;i<5;i++) {  //côté droite
		    c=tab[i][4];
			tab[i][4]=tmp[i];
			tmp[i]=c;
		}
		c=tab[3][4];
		tab[3][4]=tab[1][4];
		tab[1][4]=c;
		for(int i=0;i<5;i++) { //côté haut
			c=tab[0][i];
			tab[0][i]=tmp[i];
			tmp[i]=c;
		}

	}
	public void tabtournerDroite() {
		for(int i=0;i<3;i++) {
			this.tabtournerGauche();
		}
	}
	public T[][] getTab(){
		
		return this.tab;
	}
	@SuppressWarnings("unchecked")
	//tuile courant se compare avec la tuile gauche
	public boolean sameBordWithLeft(Tuile tuile) {
		T[][]tmp=(T[][]) tuile.getTab();
		System.out.println("tuile courant:");
		System.out.println(this);
		System.out.println("tuile left:");
		System.out.println(tuile);

		if(!(tmp[1][4].equals(tab[1][0]))) {
			return false;
		}
		if(!(tmp[2][4].equals(tab[2][0]))) {
			return false;
		}
		if(!(tmp[3][4].equals(tab[3][0]))) {
			return false;
		}
		return true;
		
	}
	//tuile courant se compare avec la tuile droite
	public boolean sameBordWithTitleRight(Tuile tuile) {
		T[][] tmp=(T[][])tuile.getTab();
		System.out.println("tuile courant:");
		System.out.println(this);
		System.out.println("tuile R:");
		System.out.println(tuile);

		if(!(tmp[1][0].equals(tab[1][4]))) {
			return false;
		}
		if(!(tmp[2][0].equals(tab[2][4]))) {
			return false;
		}
		if(!(tmp[3][0].equals(tab[3][4]))) {
			return false;
		}
		return true;
		
	}
	@SuppressWarnings("unchecked")
	//tuile courant se compare avec la tuile au dessus
	public boolean sameBordWithTitleTop(Tuile tuile) {
		System.out.println("tuile courant:");
		System.out.println(this);
		System.out.println("tuile North:");
		System.out.println(tuile);

		T[][]tmp=(T[][]) tuile.getTab();
		if(!(tmp[4][1].equals(tab[0][1]))) {
			return false;
		}
		if(!(tmp[4][2].equals(tab[0][2]))) {
			return false;
		}
		if(!(tmp[4][3].equals(tab[0][3]))) {
			return false;
		}
		return true;
		
	}
	@SuppressWarnings("unchecked")
	//tuile courant se compare avec la tuile  en dessous
	public boolean sameBordWithTitleDown(Tuile tuile) {
		T[][]tmp=(T[][]) tuile.getTab();
		System.out.println("tuile courant:");
		System.out.println(this);
		System.out.println("tuile South:");
		System.out.println(tuile);

		if(!(tmp[0][1].equals(tab[4][1]))) {
			return false;
		}
		if(!(tmp[0][2].equals(tab[4][2]))) {
			return false;
		}
		if(!(tmp[0][3].equals(tab[4][3]))) {
			return false;
		}
		return true;
		
	}
	public String firstline() {
		String st="  |";
		for(int i=1;i<=3;i++) {
			st+=tab[0][i].toString().charAt(0);
			st+="|";
		}
		st+="  ";
		return st;
	}
	public String secondline() {
		String st="|";
		for(int i=0;i<5;i++) {
			if(tab[1][i]==null) {
				st+=" |";
				continue;
			}
			st+=tab[1][i].toString().charAt(0);
			st+="|";
		}
		return st;
	}
	public String thirdline() {
		String st="|";
		for(int i=0;i<5;i++) {
			if(tab[2][i]==null) {
				st+=" |";
				continue;
			}
			st+=tab[2][i].toString().charAt(0);
			st+="|";
		}
		return st;
	}
	public String fourthline() {
		String st="|";
		for(int i=0;i<5;i++) {
			if(tab[3][i]==null) {
				st+=" |";
				continue;
			}
			st+=tab[3][i].toString().charAt(0);
			st+="|";
		}
		return st;
		
	}
	public String lastline() {
		String st="  |";
		for(int i=1;i<=3;i++) {
			st+=tab[4][i].toString().charAt(0);
			st+="|";
		}
		st+="  ";
		return st;
		
	}
	public String toString() {
		String st=this.firstline()+"\n";
		st+=this.secondline()+"\n";
		st+=this.thirdline()+"\n";
		st+=this.fourthline()+"\n";
		st+=this.lastline()+"\n";
		return st;
	}
	
	

}
