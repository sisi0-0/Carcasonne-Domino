package Carcasonne.Paysage;

public abstract class Paysage {
	public abstract String toString();
	@Override
	public boolean equals(Object t) {
		if(this==t) {
			return true;
		}else {
			return this.toString().equals(t.toString());
		}
	}
}
