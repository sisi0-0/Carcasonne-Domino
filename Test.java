
public class Test {
	public static void main(String[]args) {
		Piece p1=new Piece(1,2,3);
		Piece p2=new Piece(4,5,6);
		Piece p3=new Piece(7,8,9);
		Piece p4=new Piece(1,2,3);
		Tuile t=new Tuile(p1,p2,p3,p4);
		t.afficherTuile();
		t.TournerDroite();
		t.afficherTuile();
	}

}
