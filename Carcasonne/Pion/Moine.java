package Carcasonne.Pion;
import IG.*;

public class Moine extends Pion implements Cloneable {
	public Moine(Pion p) {
		super(p.getJoueur());
		this.setPlaced(true);
	}
	public String toString() {
		return "Moine";
	}
	public Moine clone() throws CloneNotSupportedException {
		return (Moine)super.clone();
	}


}
