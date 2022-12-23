package Carcasonne.Pion;

public class Moine extends Partisan implements Cloneable {
	public Moine() {
		super.placed=true;
	}
	public String toString() {
		return "Moine";
	}
	public Moine clone() throws CloneNotSupportedException {
		return (Moine)super.clone();
	}


}
