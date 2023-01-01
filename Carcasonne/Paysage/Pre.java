package Carcasonne.Paysage;
import Carcasonne.Pion.*;

public class Pre extends Paysage {
	public Pre() {
		this.pion=null;
	}
	public Pre(Pre a) {
		this.pion=a.pion;
	}
	@Override
	public String toString() {
		return "Pre";
	}
	@Override
	public Pion getPion() {
		return pion;
	}
	public Pion setPion(Pion p) {
		Paysan m=new Paysan(p);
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
