package IG;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

import Carcasonne.Paysage.*;


public class Tuile <T>extends JLabel {
	private Point position;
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
    public void setPosition(int x,int y) {
    	this.position=new Point(x,y);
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
		T[][]cp=(T[][])new Object[5][5];
		for(int i=0;i<tab.length;i++) {
			for(int j=0;j<tab[i].length;j++) {
				if(tab[i][j]!=null) {
					if(tab[i][j].getClass()==Integer.class) {
						cp[i][j]=tab[i][j];
					}else {
						if(tab[i][j].getClass()==Abbaye.class) {
							cp[i][j]=(T)new Abbaye((Abbaye)tab[i][j]);
						}
	                    if(tab[i][j].getClass()==Carrefour.class) {
	                    	cp[i][j]=(T) new Carrefour((Carrefour)tab[i][j]);
						}
	                    if(tab[i][j].getClass()==Pre.class) {
	                    	cp[i][j]=(T)new Pre((Pre)tab[i][j]);
						}
	                    if(tab[i][j].getClass()==Route.class) {
	                    	cp[i][j]=(T)new Route((Route)tab[i][j]);
						}
	                    if(tab[i][j].getClass()==Ville.class) {
	                    	cp[i][j]=(T)new Ville((Ville)tab[i][j]);
						}
					}
				}
			}
		}
		return cp;
	}
	@SuppressWarnings("unchecked")
	//tuile courant se compare avec la tuile gauche
	public boolean sameBordWithLeft(Tuile tuile) {
		T[][]tmp=(T[][]) tuile.getTab();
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
	
	

}
