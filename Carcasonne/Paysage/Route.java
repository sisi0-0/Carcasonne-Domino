package Carcasonne.Paysage;

import Carcasonne.Pion.*;

public class Route extends Paysage{
	public Route() {
		this.pion=null;
	}
	public Route(Route a) {
		this.pion=a.pion;
	}

	@Override
	public String toString() {
		return "Route";
	}
	@Override
	public Pion getPion() {
		return pion;
	}
	public Pion setPartisan(Pion p) {
		Voleur m=new Voleur(p);
		this.pion=m;
		return m;
	}
	@Override
	public void setPion() {
		// TODO Auto-generated method stub
		
	}
	public boolean equals(Object t) {
		if(this==t) {
			return true;
		}else {
			return this.toString().equals(t.toString());
		}
	}

}
