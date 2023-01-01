package Carcasonne.Paysage;

import Carcasonne.Pion.*;

public class Abbaye extends Paysage {
	public Abbaye() {
		this.pion=null;
	}
	public Abbaye(Abbaye a) {
		this.pion=a.pion;
	}
	@Override
	public String toString() {
		return "Abbaye";
	}

	@Override
	public Pion getPion() {
		return pion;
	}
	public Pion setPartisan(Pion p) {
		Moine m=new Moine(p);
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
