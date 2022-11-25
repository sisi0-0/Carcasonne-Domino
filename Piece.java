public class Piece{
   
    int [] valeur; 

    public Piece(int i, int j,int k) {
        this.valeur = new int[3];
        valeur[0] = i;
        valeur[1] = j;
        valeur[2] = k;
    }
    public int getValeur(int i) {
        return this.valeur[i];
    }

    @Override
    public String toString() {
        return "[" + valeur[0] + "," + valeur[1] + ","+ valeur[2]+"]";
    }
}