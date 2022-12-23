public class Case {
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
  public String xlineCaseToString(int x) {
	  switch(x) {
	  case 0:return t.firstline();
	  case 1:return t.secondline();
	  case 2:return t.thirdline();
	  case 3:return t.fourthline();
	  case 4:return t.lastline();
	  default:return null;
	  }
  }

}