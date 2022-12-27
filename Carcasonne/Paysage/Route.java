package Carcasonne.Paysage;

import Carcasonne.Pion.*;

public class Route extends Paysage{
	public Route() {
		this.partisan=null;
	}
	public Route(Route a) {
		this.partisan=a.partisan;
	}

	@Override
	public String toString() {
		return "Route";
	}
	@Override
	public Partisan getPartisan() {
		return partisan;
	}
	public Partisan setPartisan(Partisan p) {
		Voleur m=new Voleur(p);
		this.partisan=m;
		return m;
	}

}
