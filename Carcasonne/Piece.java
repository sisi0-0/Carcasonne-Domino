package Carcasonne;

public class Piece<T> {
	   T [] valeur; 

	    @SuppressWarnings("unchecked")
		public Piece(T i, T j,T k ) {
	        this.valeur = (T[])new Object[3];
	        valeur[0] = i;
	        valeur[1] = j;
	        valeur[2] = k;
	    }
	    public T getValeur(int i) {
	        return this.valeur[i];
	    }

	    @Override
	    public String toString() {
	        return "[" + valeur[0] + "," + valeur[1] + ","+ valeur[2]+"]";
	    }
}


