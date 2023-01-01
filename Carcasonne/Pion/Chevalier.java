package Carcasonne.Pion;

public class Chevalier extends Pion {
	public Chevalier(Pion p) {
		super(p.getJoueur());
		this.setPlaced(true);
	}
	public String toString() {
		return "Chevalier";
	}

}
