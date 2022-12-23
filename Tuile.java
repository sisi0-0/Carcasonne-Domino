public class Tuile extends Piece{
	Piece p1,p2,p3,p4;
	int[][] tab = new int[5][5];

	public Tuile() {
		this.p1=new Piece();
		this.p2=new Piece();
		this.p3=new Piece();
		this.p4=new Piece();
		
		tab[0][1]=p1.valeur[0];
		tab[0][2]=p1.valeur[1];
		tab[0][3]=p1.valeur[2];
		
		tab[1][0]=p2.valeur[0];
		tab[2][0]=p2.valeur[1];
		tab[3][0]=p2.valeur[2];
		
		tab[4][1]=p3.valeur[0];
		tab[4][2]=p3.valeur[1];
		tab[4][3]=p3.valeur[2];
		
		tab[1][4]=p4.valeur[0];
		tab[2][4]=p4.valeur[1];
		tab[3][4]=p4.valeur[2];

		
	}

	public void afficherTuile() {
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
	
	public void TournerDroite() {
		tab[0][1]=p2.valeur[0];
		tab[0][2]=p2.valeur[1];
		tab[0][3]=p2.valeur[2];
		
		tab[1][0]=p3.valeur[0];
		tab[2][0]=p3.valeur[1];
		tab[3][0]=p3.valeur[2];
		
		tab[4][1]=p4.valeur[0];
		tab[4][2]=p4.valeur[1];
		tab[4][3]=p4.valeur[2];
		
		tab[1][4]=p1.valeur[0];
		tab[2][4]=p1.valeur[1];
		tab[3][4]=p1.valeur[2];
			
	}
	
	public void TournerGauche() {
		
		tab[0][1]=p4.valeur[0];
		tab[0][2]=p4.valeur[1];
		tab[0][3]=p4.valeur[2];
		
		tab[1][0]=p1.valeur[0];
		tab[2][0]=p1.valeur[1];
		tab[3][0]=p1.valeur[2];
		
		tab[4][1]=p2.valeur[0];
		tab[4][2]=p2.valeur[1];
		tab[4][3]=p2.valeur[2];
		
		tab[1][4]=p3.valeur[0];
		tab[2][4]=p3.valeur[1];
		tab[3][4]=p3.valeur[2];
			
	}
	

	public Piece getP1() {
		return p1;
	}

	public Piece getP2() {
		return p2;
	}

	public Piece getP3() {
		return p3;
	}
	

	public Piece getP4() {
		return p4;
	}
	
	
}