package Carcasonne.Pion;
import IG.Joueur;
public class Pion implements Cloneable{
	private Joueur owner;
	private boolean placed; // par défaut un pion n'est pas placée
	public Pion(Joueur j) {this.placed=false;this.owner=j;};

	public Pion(Pion p) {
		this.placed=p.placed;
	}
	public String toString() {
		return "Pion";
	}
	public boolean getPlaced() {
		return this.placed;
	}
	public void setPlaced(boolean p) {
		this.placed=p;
	}
	public Joueur getJoueur() {
		return this.owner;
	}


}
