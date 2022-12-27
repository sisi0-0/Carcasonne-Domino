package Carcasonne.Pion;

public class Voleur extends Partisan {
	public Voleur(Partisan p) {
		super(p.getCouleur());
		this.setPlaced(true);
	}
	public String toString() {
		return "Voleur";
	}


}
