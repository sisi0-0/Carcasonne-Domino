public abstract class Case {
   boolean occupee;
   Tuile t;

  public Case(){
    this.occupee = false;
   
    this.t=null;
  }

  public boolean estOccupee() {
    return occupee;
  }

  public void PoserTuile(Tuile t){
    occupee = true;
    this.t = t;
  }

  public Tuile getTuile() {
    return t;
  }

  public abstract int getValeur();
}