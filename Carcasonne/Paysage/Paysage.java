package Carcasonne.Paysage;
import Carcasonne.Pion.*;

public abstract class Paysage {
	protected Pion pion;
	public abstract String toString();
	@Override
	public boolean equals(Object t) {
		if(this==t) {
			return true;
		}else {
			return this.toString().equals(t.toString());
		}
	}
	public  Pion getPion() {
		return this.pion;
	}
	public abstract void setPion();
}
