
import Carcasonne.Paysage.*;

public class Tuile<T> {
	T[][] tab = (T[][])new Object[5][5];
	public Tuile(T[][] t) {
		for(int i=0;i<5;i++) {
			for(int j=0;j<5;j++) {
				tab[i][j]=t[i][j];
			}
		}
	}
	public void afficherTuile () {
		System.out.print("  |");
		System.out.print(tab[0][1]);
		System.out.print("|");
		System.out.print(tab[0][2]);
		System.out.print("|");
		System.out.print(tab[0][3]);
		System.out.print("|    ");
		System.out.println();
		System.out.print("|");
		System.out.print(tab[1][0]);
		System.out.print("|");
		System.out.print("     |");
		System.out.print(tab[1][4]);
		System.out.print("|");
		System.out.println();
		System.out.print("|");
		System.out.print(tab[2][0]);
		//System.out.print("|");
		System.out.print("|     ");
		System.out.print("|");
		System.out.print(tab[2][4]);
		System.out.print("|");
		System.out.println();
		System.out.print("|");
		System.out.print(tab[3][0]);
		System.out.print("|");
		System.out.print("     |");
		System.out.print(tab[3][4]);
		System.out.print("|");
		System.out.println();
		System.out.print("  |");
		System.out.print(tab[4][1]);
		System.out.print("|");
		System.out.print(tab[4][2]);
		System.out.print("|");
		System.out.print(tab[4][3]);
		System.out.print("|");
		System.out.println();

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

	@Override
	public String toString() {
		String st=this.firstline()+"\n";
		st+=this.secondline()+"\n";
		st+=this.thirdline()+"\n";
		st+=this.fourthline()+"\n";
		st+=this.lastline()+"\n";
		return st;
		
	/*	for(int i=0;i<5;i++) {
			st+="|";
			for(int j=0;j<5;j++) {
				if(tab[i][j]==null){
					st+=" |";
					continue;
				}
				st+=tab[i][j].toString().substring(0, 1)+"|";
				
			}
			st+="\n";
		}
		return st;*/
	}
	
	public void tournerGauche() {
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
	public void tournerDroite() {
		for(int i=0;i<3;i++) {
			this.tournerGauche();
		}
	}
	public T[][] getTab(){
		return this.tab;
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
		if(!(tmp[0][1]==tab[4][1])) {
			return false;
		}
		if(!(tmp[0][2]==tab[4][2])) {
			return false;
		}
		if(!(tmp[0][3]==tab[4][3])) {
			return false;
		}
		return true;
		
	}


	

}
