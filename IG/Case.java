package IG;

import java.util.ArrayList;

public class Case {
   //Si le champs Tuile Case null alors la Case est libre sinon la Case est occupé
	//le champs positionlibre indique les positions libres autour de la Case dans la tableau
   private Tuile t;
   private Point tuileLocation;
   private ArrayList<Point>positionslibre;
   
   //pour faire la correspondance avec les positions de IG , 
   //x indique le numero de colonne et y le numero de ligne du tableau de Cases

  public Case(int x,int y){
    this.t=null;
    tuileLocation=new Point(x,y);
    initpositionLibre();
  }

  public boolean estOccupee() {
	  return (t!=null);
  }

  public void PoserTuile(Tuile t){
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
  private void  initpositionLibre(){
	// ajouter la position Nord,Sud,Ouest et Est 
	  positionslibre=new ArrayList<Point>();
	  Point p=this.tuileLocation;
	  
	  if(p.getY()>0) {
		  positionslibre.add(new Point((int)p.getX(),(int)p.getY()-1));
	  }
	  if(p.getY()<71) {
		  positionslibre.add(new Point((int)p.getX(),(int)p.getY()+1));
	  }
	  
	  if(p.getX()>0) { 
		  positionslibre.add(new Point((int)p.getX()-1,(int)p.getY()));
	  }
	  if(p.getX()<71) {
		  positionslibre.add(new Point((int)p.getX()+1,(int)p.getY()));
	  }
	  
  }
  public ArrayList<Point> getPositionslibre(){
	  return this.positionslibre;
  }

}