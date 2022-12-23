package Carcasonne;

import java.util.ArrayList;
import java.util.Random;

public class Sac {
	ArrayList<Tuile>sac=new ArrayList<>();
	public Sac() {
		generateTuiles();
		melangeCarte();
	}
	
	public void generateTuiles() {
		Paysage [][]p=new Paysage[5][5];
		//1er Tuile
		//milieu
		for(int i=1;i<=3;i++) {
			for(int j=1;j<=3;j++) {
				p[i][j]=new Route();
			}
		}
		//côté haut
		p[0][1]=new Pre();
		p[0][2]=new Pre();
		p[0][3]=new Pre();
		//coté gauche
		p[1][0]=new Pre();
		p[2][0]=new Route();
		p[3][0]=new Pre();
		//côté bas
		p[4][1]=new Pre();
		p[4][2]=new Route();
		p[4][3]=new Pre();
		//coté droite
		p[1][4]=new Pre();
		p[2][4]=new Pre();
		p[3][4]=new Pre();
		//1er carte apparait 9 fois dans le jeu .
		for(int i=0;i<9;i++) {
			this.sac.add(new Tuile(p));
		}
		
		//2eme Tuile
		//milieu
		for(int i=1;i<=3;i++) {
			for(int j=1;j<=3;j++) {
				p[i][j]=new Pre();
				}
		}
		//côté haut
		p[0][1] = new Ville();
		p[0][2] = new Ville();
		p[0][3] = new Ville();
		//coté gauche
		p[1][0] = new Pre();
		p[2][0] = new Pre();
		p[3][0] = new Pre();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Route();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Pre();
		p[2][4] = new Route();
		p[3][4] = new Pre();
		//2eme carte apparait 3 fois dans le jeu .
		for (int i = 0 ; i < 3 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//3eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Pre();
			}
		}
		//côté haut
		p[0][1] = new Ville();
		p[0][2] = new Ville();
		p[0][3] = new Ville();
		//coté gauche
		p[1][0] = new Ville();
		p[2][0] = new Ville();
		p[3][0] = new Ville();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Route();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Pre();
		p[2][4] = new Route();
		p[3][4] = new Pre();
		//3eme carte apparait 2 fois dans le jeu .
		for (int i = 0 ; i < 2 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//4eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Ville();
			}
		}
		//côté haut
		p[0][1] = new Ville();
		p[0][2] = new Ville();
		p[0][3] = new Ville();
		//coté gauche
		p[1][0] = new Ville();
		p[2][0] = new Ville();
		p[3][0] = new Ville();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Route();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Ville();
		p[2][4] = new Ville();
		p[3][4] = new Ville();
		//4eme carte apparait 1 fois dans le jeu .
		for (int i = 0 ; i < 1 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//5eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Ville();
			}
		}
		//côté haut
		p[0][1] = new Ville();
		p[0][2] = new Ville();
		p[0][3] = new Ville();
		//coté gauche
		p[1][0] = new Ville();
		p[2][0] = new Ville();
		p[3][0] = new Ville();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Pre();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Ville();
		p[2][4] = new Ville();
		p[3][4] =new Pre();
		//5eme carte apparait 1 fois dans le jeu .
		for (int i = 0 ; i < 1 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//6eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Ville();
			}
		}
		//côté haut
		p[0][1] = new Ville();
		p[0][2] = new Ville();
		p[0][3] = new Ville();
		//coté gauche
		p[1][0] = new Ville();
		p[2][0] = new Ville();
		p[3][0] = new Ville();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Route();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Pre();
		p[2][4] = new Route();
		p[3][4] =new Pre();
		//6eme carte apparait 3 fois dans le jeu .
		for (int i = 0 ; i < 3 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//7eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Carrefour();
			}
		}
		//côté haut
		p[0][1] = new Ville();
		p[0][2] = new Ville();
		p[0][3] = new Ville();
		//coté gauche
		p[1][0] = new Pre();
		p[2][0] = new Route();
		p[3][0] = new Pre();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Route();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Pre();
		p[2][4] = new Route();
		p[3][4] =new Pre();
		//7eme carte apparait 3 fois dans le jeu .
		for (int i = 0 ; i < 3 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//8eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Route();
			}
		}
		//côté haut
		p[0][1] = new Pre();
		p[0][2] = new Route();
		p[0][3] = new Pre();
		//coté gauche
		p[1][0] = new Pre();
		p[2][0] = new Pre();
		p[3][0] = new Pre();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Route();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Pre();
		p[2][4] = new Pre();
		p[3][4] =new Pre();
		//8eme carte apparait 8 fois dans le jeu .
		for (int i = 0 ; i < 8 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//9eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Carrefour();
			}
		}
		//côté haut
		p[0][1] = new Pre();
		p[0][2] = new Pre();
		p[0][3] = new Pre();
		//coté gauche
		p[1][0] = new Pre();
		p[2][0] = new Route();
		p[3][0] = new Pre();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Route();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Pre();
		p[2][4] = new Route();
		p[3][4] =new Pre();
		//9eme carte apparait 4 fois dans le jeu .
		for (int i = 0 ; i < 4 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//10 eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Pre();
			}
		}
		//côté haut
		p[0][1] = new Ville();
		p[0][2] = new Ville();
		p[0][3] = new Ville();
		//coté gauche
		p[1][0] = new Pre();
		p[2][0] = new Pre();
		p[3][0] = new Pre();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Pre();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Pre();
		p[2][4] = new Pre();
		p[3][4] =new Pre();
		//10 eme carte apparait 5 fois dans le jeu .
		for (int i = 0 ; i < 5 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//11 eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Pre();
			}
		}
		//côté haut
		p[0][1] = new Ville();
		p[0][2] = new Ville();
		p[0][3] = new Ville();
		//coté gauche
		p[1][0] = new Pre();
		p[2][0] = new Pre();
		p[3][0] = new Pre();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Pre();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Ville();
		p[2][4] = new Ville();
		p[3][4] =new Ville();
		//11 eme carte apparait 2 fois dans le jeu .
		for (int i = 0 ; i < 2 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//12eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Ville();
			}
		}
		//côté haut
		p[0][1] = new Ville();
		p[0][2] = new Ville();
		p[0][3] = new Ville();
		//coté gauche
		p[1][0] = new Ville();
		p[2][0] = new Ville();
		p[3][0] = new Ville();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Pre();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Ville();
		p[2][4] = new Ville();
		p[3][4] =new Ville();
		//12eme carte apparait 3 fois dans le jeu.
		for (int i = 0 ; i < 3 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//13eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Abbaye();
			}
		}
		//côté haut
		p[0][1] = new Pre();
		p[0][2] = new Pre();
		p[0][3] = new Pre();
		//coté gauche
		p[1][0] = new Pre();
		p[2][0] = new Pre();
		p[3][0] = new Pre();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Pre();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Pre();
		p[2][4] = new Pre();
		p[3][4] =new Pre();
		//13eme carte apparait 4 fois dans le jeu.
		for (int i = 0 ; i < 4 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//14eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Abbaye();
			}
		}
		//côté haut
		p[0][1] = new Pre();
		p[0][2] = new Pre();
		p[0][3] = new Pre();
		//coté gauche
		p[1][0] = new Pre();
		p[2][0] = new Pre();
		p[3][0] = new Pre();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Route();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Pre();
		p[2][4] = new Pre();
		p[3][4] =new Pre();
		//14eme carte apparait 2 fois dans le jeu.
		for (int i = 0 ; i < 2 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//15eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Pre();
			}
		}
		//côté haut
		p[0][1] = new Ville();
		p[0][2] = new Ville();
		p[0][3] = new Ville();
		//coté gauche
		p[1][0] = new Ville();
		p[2][0] = new Ville();
		p[3][0] = new Ville();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Pre();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Pre();
		p[2][4] = new Pre();
		p[3][4] =new Pre();
		//15eme carte apparait 3 fois dans le jeu.
		for (int i = 0 ; i < 3 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//16eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Ville();
			}
		}
		//côté haut
		p[0][1] = new Pre();
		p[0][2] = new Pre();
		p[0][3] = new Pre();
		//coté gauche
		p[1][0] = new Ville();
		p[2][0] = new Ville();
		p[3][0] = new Ville();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Pre();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Ville();
		p[2][4] = new Ville();
		p[3][4] =new Ville();
		//16eme carte apparait 2 fois dans le jeu.
		for (int i = 0 ; i < 2 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//17eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Route();
			}
		}
		//côté haut
		p[0][1] = new Ville();
		p[0][2] = new Ville();
		p[0][3] = new Ville();
		//coté gauche
		p[1][0] = new Pre();
		p[2][0] = new Route();
		p[3][0] = new Pre();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Pre();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Pre();
		p[2][4] = new Route();
		p[3][4] =new Pre();
		//17eme carte apparait 4 fois dans le jeu.
		for (int i = 0 ; i < 4 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//18eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Pre();
			}
		}
		//côté haut
		p[0][1] = new Ville();
		p[0][2] = new Ville();
		p[0][3] = new Ville();
		//coté gauche
		p[1][0] = new Pre();
		p[2][0] = new Route();
		p[3][0] = new Pre();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Route();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Pre();
		p[2][4] = new Pre();
		p[3][4] =new Pre();
		//18eme carte apparait 3 fois dans le jeu.
		for (int i = 0 ; i < 3 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//19eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Ville();
			}
		}
		//côté haut
		p[0][1] = new Pre();
		p[0][2] = new Pre();
		p[0][3] = new Pre();
		//coté gauche
		p[1][0] = new Ville();
		p[2][0] = new Ville();
		p[3][0] = new Ville();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Pre();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Ville();
		p[2][4] = new Ville();
		p[3][4] =new Ville();
		//19eme carte apparait 1 fois dans le jeu.
		for (int i = 0 ; i < 1 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//20eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Ville();
			}
		}
		//côté haut
		p[0][1] = new Ville();
		p[0][2] = new Ville();
		p[0][3] = new Ville();
		//coté gauche
		p[1][0] = new Ville();
		p[2][0] = new Ville();
		p[3][0] = new Ville();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Route();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Ville();
		p[2][4] = new Ville();
		p[3][4] =new Ville();
		//20eme carte apparait 2 fois dans le jeu.
		for (int i = 0 ; i < 2 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//21eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Ville();
			}
		}
		//côté haut
		p[0][1] = new Ville();
		p[0][2] = new Ville();
		p[0][3] = new Ville();
		//coté gauche
		p[1][0] = new Ville();
		p[2][0] = new Ville();
		p[3][0] = new Ville();
		//côté bas
		p[4][1] = new Ville();
		p[4][2] = new Ville();
		p[4][3] = new Ville();
		//coté droite
		p[1][4] = new Ville();
		p[2][4] = new Ville();
		p[3][4] =new Ville();
		//21eme carte apparait 1 fois dans le jeu.
		for (int i = 0 ; i < 1 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//22eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Carrefour();
			}
		}
		//côté haut
		p[0][1] = new Pre();
		p[0][2] = new Route();
		p[0][3] = new Pre();
		//coté gauche
		p[1][0] = new Pre();
		p[2][0] = new Route();
		p[3][0] = new Pre();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Route();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Pre();
		p[2][4] = new Route();
		p[3][4] =new Pre();
		//22eme carte apparait 1 fois dans le jeu.
		for (int i = 0 ; i < 1 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//23eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Pre();
			}
		}
		//côté haut
		p[0][1] = new Ville();
		p[0][2] = new Ville();
		p[0][3] = new Ville();
		//coté gauche
		p[1][0] = new Ville();
		p[2][0] = new Ville();
		p[3][0] = new Ville();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Pre();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Pre();
		p[2][4] = new Pre();
		p[3][4] =new Pre();
		//23eme carte apparait 2 fois dans le jeu.
		for (int i = 0 ; i < 2 ; i++) {
			this.sac.add(new Tuile(p));
		}
		//24eme Tuile
		//milieu
		for (int i = 1 ; i <= 3 ; i++) {
			for (int j = 1 ; j <= 3 ; j++) {
				p[i][j] = new Pre();
			}
		}
		//côté haut
		p[0][1] = new Pre();
		p[0][2] = new Pre();
		p[0][3] = new Pre();
		//coté gauche
		p[1][0] = new Ville();
		p[2][0] = new Ville();
		p[3][0] = new Ville();
		//côté bas
		p[4][1] = new Pre();
		p[4][2] = new Pre();
		p[4][3] = new Pre();
		//coté droite
		p[1][4] = new Ville();
		p[2][4] = new Ville();
		p[3][4] =new Ville();
		//24eme carte apparait 3 fois dans le jeu.
		for (int i = 0 ; i < 3 ; i++) {
			this.sac.add(new Tuile(p));
		}

	}
	public Tuile pioche() {
		Tuile tmp=this.sac.get(0);
		sac.remove(0);
		return tmp; 
	}
	public void melangeCarte() {
		Random rd=new Random();
		int nbrdecaler;
		int elemDecaler;
		for(int i=0;i<72;i++) {
			nbrdecaler=rd.nextInt(10);
			elemDecaler=rd.nextInt(sac.size()-1);
			while(nbrdecaler!=0) {
				decalerUnCase(elemDecaler);
				nbrdecaler--;
			}
		}
		
	}
	public void decalerUnCase(int i) {
		int j=(i+1)%sac.size();
		Tuile tmp=sac.get(j);
		Tuile tmp2=sac.get(i);
		sac.set(i, tmp);
		sac.set(j, tmp2);
	}
	public int getSize() {
		return sac.size();
	}
	

}
