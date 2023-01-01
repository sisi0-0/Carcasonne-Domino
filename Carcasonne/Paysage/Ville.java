package Carcasonne.Paysage;

import Carcasonne.Pion.*;

public class Ville extends Paysage {
	public Ville() {
		this.pion=null;
	}
	public Ville(Ville a) {
		this.pion=a.pion;
	}
	@Override
	public String toString() {
		return "Ville";
	}
	public Pion getPartisan() {
		return pion;
	}
	public Pion setPion(Pion p) {
		Chevalier m=new Chevalier(p);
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
