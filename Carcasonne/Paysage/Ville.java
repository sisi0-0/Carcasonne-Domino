package Carcasonne.Paysage;

import Carcasonne.Pion.*;

public class Ville extends Paysage {
	public Ville() {
		this.partisan=null;
	}
	public Ville(Ville a) {
		this.partisan=a.partisan;
	}
	@Override
	public String toString() {
		return "Ville";
	}
	public Partisan getPartisan() {
		return partisan;
	}
	public Partisan setPartisan(Partisan p) {
		Chevalier m=new Chevalier(p);
		this.partisan=m;
		return m;
	}
	
}
