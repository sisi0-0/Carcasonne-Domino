public class Tuile{
	Piece p1,p2,p3,p4;

	public Tuile(Piece p1, Piece p2, Piece p3,Piece p4) {
		this.p1=p1;
		this.p2=p2;
		this.p3=p3;
		this.p4=p4;
		
	}

	public void afficherTuile() {
		System.out.print("  ");
		System.out.print(this.p1.getValeur(0));
		System.out.print(this.p1.getValeur(1));
		System.out.print(this.p1.getValeur(2));
		System.out.print("   ");
		System.out.println();
		System.out.print(this.p2.getValeur(0));
		System.out.print("    ");
		System.out.print(this.p4.getValeur(0));
		System.out.println();
		System.out.print(this.p2.getValeur(1));
		System.out.print("    ");
		System.out.print(this.p4.getValeur(1));
		System.out.println();
		System.out.print(this.p2.getValeur(2));
		System.out.print("    ");
		System.out.print(this.p4.getValeur(2));
		System.out.println();
		System.out.print("  ");
		System.out.print(this.p3.getValeur(0));
		System.out.print(this.p3.getValeur(1));
		System.out.print(this.p3.getValeur(2));
		System.out.print(" ");
		System.out.println();
		
	}
	
	public void TournerDroite() {
		Piece p=p1;
		p1=p2;
		p2=p3;
		p3=p4;
		p4=p;
			
	}
	
	public void TournerGauche() {
		Piece p=p1;
		p1=p4;
		p4=p3;
		p3=p2;
		p2=p;
			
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