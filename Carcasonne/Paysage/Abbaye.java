package Carcasonne.Paysage;

import Carcasonne.Pion.*;

public class Abbaye extends Paysage {
	public Abbaye() {
		this.partisan=null;
	}
	public Abbaye(Abbaye a) {
		this.partisan=a.partisan;
	}
	@Override
	public String toString() {
		return "Abbaye";
	}

	@Override
	public Partisan getPartisan() {
		return partisan;
	}
	public Partisan setPartisan(Partisan p) {
		Moine m=new Moine(p);
		this.partisan=m;
		return m;
	}

}
