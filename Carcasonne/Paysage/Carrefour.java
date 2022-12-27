package Carcasonne.Paysage;

import Carcasonne.Pion.Moine;
import Carcasonne.Pion.Partisan;

public class Carrefour extends Paysage {
	public Carrefour() {
		this.partisan=null;
	}
	public Carrefour(Carrefour a) {
		this.partisan=a.partisan;
	}

	@Override
	public String toString() {
		return "Carrefour";
	}
	public Partisan setPartisan(Partisan p) {
		return null;
	}

	

}
