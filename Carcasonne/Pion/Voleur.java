package Carcasonne.Pion;

public class Voleur extends Pion {
	public Voleur(Pion p) {
		super(p.getJoueur());
		this.setPlaced(true);
	}
	public String toString() {
		return "Voleur";
	}


}
