package Carcasonne.Pion;

public class Paysan extends Pion {
	public Paysan(Pion p) {
		super(p.getJoueur());
		this.setPlaced(true);
	}
	public String toString() {
		return "Paysan";
	}


}
