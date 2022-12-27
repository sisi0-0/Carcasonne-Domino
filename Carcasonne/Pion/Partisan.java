package Carcasonne.Pion;

public class Partisan implements Cloneable{
	private String couleur;
	private boolean placed; // par défaut un partisan n'est pas placée
	public Partisan(String c) {this.placed=false;this.couleur=c;};

	public Partisan(Partisan p) {
		this.placed=p.placed;
	}
	public String toString() {
		return "Partisan";
	}
	public String getCouleur() {
		return this.couleur;
	}
	public boolean getPlaced() {
		return this.placed;
	}
	public void setPlaced(boolean p) {
		this.placed=p;
	}


}
