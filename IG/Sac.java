package IG;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

import Carcasonne.Paysage.*;

public class Sac {
	ArrayList<Tuile>tuiles=new ArrayList<>();
	
	public Sac() throws IOException {
		CarcasonneTuiles();
		melangeCarte();
		
	}
public void CarcasonneTuiles() throws IOException {
		
		//1er carte apparait 9 fois dans le jeu .
		this.generatedTuiles(1, 9);
		
		//2eme carte apparait 3 fois dans le jeu .
		this.generatedTuiles(2, 3);
		
		//3eme carte apparait 2 fois dans le jeu .
		this.generatedTuiles(3, 2);
		
		//4eme carte apparait 1 fois dans le jeu .
	    this.generatedTuiles(4, 1);
		
		
		//5eme carte apparait 1 fois dans le jeu .
	    this.generatedTuiles(5, 1);
		
		//6eme carte apparait 3 fois dans le jeu .
	    this.generatedTuiles(6, 3);
		//7eme Tuile
		
		//7eme carte apparait 3 fois dans le jeu .
	    this.generatedTuiles(7, 3);
		//8eme Tuile
		
		//8eme carte apparait 8 fois dans le jeu .
	    this.generatedTuiles(8, 8);
		//9eme Tuile
		
		//9eme carte apparait 4 fois dans le jeu .
	    this.generatedTuiles(9, 4);
		//10 eme Tuile
		
		//10 eme carte apparait 5 fois dans le jeu .
	    this.generatedTuiles(10, 5);
		//11 eme Tuile
		
		
		//11 eme carte apparait 2 fois dans le jeu .
	    this.generatedTuiles(11, 2);
		
		//12eme carte apparait 3 fois dans le jeu.
	    this.generatedTuiles(12, 3);
		//13eme carte apparait 4 fois dans le jeu.
	    this.generatedTuiles(13, 4);
		
		//14eme carte apparait 2 fois dans le jeu.
	    this.generatedTuiles(14, 2);
		//15eme Tuile
	    this.generatedTuiles(15, 3);
		//15eme carte apparait 3 fois dans le jeu.
	    this.generatedTuiles(15, 3);
	    
		//16eme carte apparait 2 fois dans le jeu.
	    this.generatedTuiles(16, 2);
		
		//17eme carte apparait 4 fois dans le jeu.
	    this.generatedTuiles(17, 4);
		
		//18eme carte apparait 3 fois dans le jeu.
	    this.generatedTuiles(18, 3);
	
		//19eme carte apparait 1 fois dans le jeu.
	    this.generatedTuiles(19, 1);
	
		//20eme carte apparait 2 fois dans le jeu.
	    this.generatedTuiles(20, 2);
		
		//21eme carte apparait 1 fois dans le jeu.
	    this.generatedTuiles(21, 1);
	
		
		//22eme carte apparait 1 fois dans le jeu.
	    this.generatedTuiles(22, 1);
		
		
		//23eme carte apparait 2 fois dans le jeu.
	    this.generatedTuiles(23, 2);
	
		//24eme carte apparait 3 fois dans le jeu.
	    this.generatedTuiles(24, 3);
	   

	}
	private void generatedTuiles(int numeroTile,int nbreApparition) throws IOException {
		for(int i=0;i<nbreApparition;i++) {
			Paysage[][]tab=generatetabCarc(numeroTile);
			@SuppressWarnings("unchecked")
			String path="./tiles/"+numeroTile+".png";
			System.out.println(path);
			Tuile <Paysage>t=new Tuile("./tiles/"+numeroTile+".png",""+numeroTile,tab);
			this.tuiles.add(t);
		}
	}
	
	private Paysage[][] generatetabCarc(int numero) {
		Paysage[][] t=null;
		switch(numero) {
		case 1:t=firstTile();break;
		case 2:t=secondTile();break;
		case 3:t=thirdTile();break;
		case 4:t=fourthTile();break;
		case 5:t=fivethTile();break;
		case 6:t=sixthTile();break;
		case 7:t=seventhTile();break;
		case 8:t=eighthTile();break;
		case 9:t=ninethTile();break;
		case 10:t=tenthTile();break;
		case 11:t=eleventhTile();break;
		case 12:t=twelvethTile();break;
		case 13:t=ThirteenthTile();break;
		case 14:t=fourteenthTile();break;
		case 15:t=fifteenthTile();break;
		case 16:t=sixteenthTile();break;
		case 17:t=seventeenthTile();break;
		case 18:t=eighteenthTile();break;
		case 19:t=nineteenthTile();break;
		case 20:t=twentythTile();break;
		case 21:t=twentyfirsthTile();break;
		case 22:t=twentyfsecondTile();break;
		case 23:t=twentythirdTile();break;
		default:t=twentyfourthTile();break;
		}
		return t;
	}
	
	
	
	
	
	
	
	
	private Paysage[][] firstTile() {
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
		
		return p;
	}
	private Paysage[][] secondTile() {
		Paysage [][]p=new Paysage[5][5];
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
		return  p;
	}
	
	private Paysage[][] thirdTile() {
		Paysage [][]p=new Paysage[5][5];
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
		return p;
				
	}
	private Paysage[][] fourthTile() {
		Paysage [][]p=new Paysage[5][5];
		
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
		
		return p;
	}
	private Paysage[][] fivethTile() {
		Paysage [][]p=new Paysage[5][5];
		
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
		return p;
	}
	
	private Paysage[][] sixthTile() {
		Paysage [][]p=new Paysage[5][5];
		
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
		
		return p;
	}
	private Paysage[][] seventhTile() {
		Paysage [][]p=new Paysage[5][5];
		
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
		
				
		return p;
	}
	private Paysage[][] eighthTile() {
		Paysage [][]p=new Paysage[5][5];
		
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
		
		return p;
	}
	private Paysage[][] ninethTile() {
		Paysage [][]p=new Paysage[5][5];
		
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
				
		return p;
	}
	private Paysage[][] tenthTile() {
		Paysage [][]p=new Paysage[5][5];
		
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

		return p;
	}
	private Paysage[][] eleventhTile() {
		Paysage [][]p=new Paysage[5][5];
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
		
		return p;
	}
	private Paysage[][] twelvethTile() {
		Paysage [][]p=new Paysage[5][5];
	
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
		
		return p;
	}
	private Paysage[][] ThirteenthTile() {
		Paysage [][]p=new Paysage[5][5];
		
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
		
		return p;
	}
	private Paysage[][] fourteenthTile() {
		Paysage [][]p=new Paysage[5][5];
		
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
		
		return p;
	}
	private Paysage[][] fifteenthTile() {
		Paysage [][]p=new Paysage[5][5];
		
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
		
		return p;
	}
	private Paysage[][] sixteenthTile() {
		Paysage [][]p=new Paysage[5][5];
		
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
		
		return p;
	}
	private Paysage[][] seventeenthTile() {
		Paysage [][]p=new Paysage[5][5];
		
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
		
		return p;
	}
	private Paysage[][] eighteenthTile() {
		Paysage [][]p=new Paysage[5][5];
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
		
		return p;
	}
	private Paysage[][] nineteenthTile() {
		Paysage [][]p=new Paysage[5][5];
	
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
		
		return p;
	}
	private Paysage[][] twentythTile() {
		Paysage [][]p=new Paysage[5][5];
		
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
		
		return p;
	}
	private Paysage[][] twentyfirsthTile() {
		Paysage [][]p=new Paysage[5][5];
		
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
		
		return p;
	}
	private Paysage[][] twentyfsecondTile() {
		Paysage [][]p=new Paysage[5][5];
		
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
		
		return p;
	}
	private Paysage[][] twentythirdTile() {
		Paysage [][]p=new Paysage[5][5];
	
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
		
		return p;
	}
	private Paysage[][] twentyfourthTile() {
		Paysage [][]p=new Paysage[5][5];
	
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
		
		return p;
	}
	public void melangeCarte() {
		Random rd=new Random();
		int nbrdecaler;
		for(int i=0;i<tuiles.size();i++) {
			nbrdecaler=rd.nextInt(tuiles.size());
			while(nbrdecaler!=0) {
				decalerUnCase(i);
				nbrdecaler--;
			}
		}
		
	}
	public void decalerUnCase(int i) {
		int j=(i+1)%tuiles.size();
		Tuile tmp=tuiles.get(j);
		Tuile tmp2=tuiles.get(i);
		tuiles.set(i, tmp);
		tuiles.set(j, tmp2);
	}
	public int getSize() {
		return tuiles.size();
	}
	//getTuile est appeler lorsque LaTuile 
	public Tuile getTuile() {
		if(this.tuiles.size()>0) {
			return this.tuiles.remove(0);
		}
		return null;
		
	}
	

}
