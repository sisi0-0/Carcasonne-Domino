package Carcasonne.Paysage;

import Carcasonne.Pion.*;

public class Carrefour extends Paysage {
	public Carrefour() {
		this.pion=null;
	}
	public Carrefour(Carrefour a) {
		this.pion=a.pion;
	}

	@Override
	public String toString() {
		return "Carrefour";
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
