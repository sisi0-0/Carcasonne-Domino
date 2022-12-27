package Carcasonne.Pion;

public class Moine extends Partisan implements Cloneable {
	public Moine(Partisan p) {
		super(p.getCouleur());
		this.setPlaced(true);
	}
	public String toString() {
		return "Moine";
	}
	public Moine clone() throws CloneNotSupportedException {
		return (Moine)super.clone();
	}


}
