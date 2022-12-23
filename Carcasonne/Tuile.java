package Carcasonne;

public class Tuile  {
	private Paysage[][]tab=new Paysage[5][5];
	public Tuile(Paysage[][] t) {
		for(int i=0;i<5;i++) {
			for(int j=0;j<5;j++) {
				tab[i][j]=t[i][j];
			}
		}
	}
	public String toSring() {
		String st="";
		for(int i=0;i<5;i++) {
			for(int j=0;j<5;j++) {
				if((i==0 && (j==0 || j==4)) ||(i==4 && (j==0 || j==4))){
					st+=" ";
					continue;
				}
				st+=tab[i][j].toString().substring(0, 1);
			}
			st+="\n";
		}
		return st;
	}
	public void tournerGauche() {
		Paysage[]tmp=new Paysage[5];
		// on sauvegarde  la côté haut dans un autre tableau
		for(int i=0;i<5;i++) {
			tmp[i]=tab[0][i];
		}
		// on échange les valeurs du tab. tmp avec la côté gauche
		// puis on echange la dernier element de coté gauche avec son premier élement
		Paysage c;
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
	

}
