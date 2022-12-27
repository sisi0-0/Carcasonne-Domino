package Carcasonne.Pion;

public class Paysan extends Partisan {
	public Paysan(Partisan p) {
		super(p.getCouleur());
		this.setPlaced(true);
	}
	public String toString() {
		return "Paysan";
	}


}
