package Carcasonne.Paysage;
import Carcasonne.Pion.*;

public class Pre extends Paysage {
	public Pre() {
		this.partisan=null;
	}
	public Pre(Pre a) {
		this.partisan=a.partisan;
	}
	@Override
	public String toString() {
		return "Pre";
	}
	@Override
	public Partisan getPartisan() {
		return partisan;
	}
	public Partisan setPartisan(Partisan p) {
		Paysan m=new Paysan(p);
		this.partisan=m;
		return m;
	}

}
