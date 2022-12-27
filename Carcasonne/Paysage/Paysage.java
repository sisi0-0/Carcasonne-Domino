package Carcasonne.Paysage;
import Carcasonne.Pion.*;

public abstract class Paysage {
	protected Partisan partisan;
	public abstract String toString();
	@Override
	public boolean equals(Object t) {
		if(this==t) {
			return true;
		}else {
			return this.toString().equals(t.toString());
		}
	}
	public  Partisan getPartisan() {
		return this.partisan;
	}
}
