package Carcasonne.Pion;

public class Chevalier extends Partisan {
	public Chevalier(Partisan p) {
		super(p.getCouleur());
		this.setPlaced(true);
	}
	public String toString() {
		return "Chevalier";
	}

}
