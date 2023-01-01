package IG;

import java.io.IOException;
import java.util.ArrayList;

public class Model {
	private Sac sac;
	private ArrayList<Joueur>joueurs;
	private Case[][]plateau=new Case[72][72];
	//champs Locationpossible stocke les positions libres des Cases occupé
	private ArrayList<Point>Locationpossible=new ArrayList<>();
	private ArrayList<Tuile>tileplaced=new ArrayList<>();
	//champs stocke le tuile qui vient de piocher 
	private Tuile CurrentTile;
	public Model() throws IOException {
		this.sac=new Sac();
		initPlateau();
		
	}
	public void initPlateau() {
		for(int i=0;i<72;i++) { // i->y
			for(int j=0;j<72;j++) { //  j->x
				plateau[i][j]=new Case(j,i);
			}
		}
		//une premiers Tuile est placé au milieu de plateau
		piocher();
		plateau[71/2][71/2].PoserTuile(CurrentTile);
		this.ajoutdesLocationPosible(plateau[71/2][71/2]);
		piocher();
		
	}
	public void ajoutdesLocationPosible(Case c) {	
		for(Point tmp:c.getPositionslibre()) {
			if(!plateau[tmp.getY()][tmp.getX()].estOccupee()) {
				if(!this.Locationpossible.contains(tmp)) {
				    this.Locationpossible.add(tmp);
				}
			}
		}
	}
	public ArrayList<Point> getLocationpossible(){
		return this.Locationpossible;
	}
	
	public void piocher() {
		this.CurrentTile=sac.piocher();
	}
	
	public Case[][] getPlateau(){
		Case[][] copie=new Case[72][72];
		for(int i=0;i<72;i++) {
			for(int j=0;j<72;j++) {
				copie [i][j]=this.plateau[i][j];
			}
		}
		return copie;
	}
	
	public boolean estPoserTuile(int x,int y) {
		if(estPosable(y,x,this.CurrentTile)) {
			this.plateau[y][x].PoserTuile(CurrentTile);
			this.Locationpossible.remove(new Point(x,y));
			this.ajoutdesLocationPosible(this.plateau[y][x]);
			piocher();
			return true;
		}
		return false;
		
	}
	
	
	public void SkipTuile() {
		piocher();
		System.out.println();
	}
	
	
	// la methode estPosable verifie si la tuile a une correspondance bord à bord avec celles qui y sont déjà.
		 public boolean estPosable(int i,int j,Tuile t) {
			System.out.println("x="+i+" y="+j);
			System.out.println("Votre Tuile");
			System.out.println(this.CurrentTile);
			 if(existLeftTuile(i,j)||existRightTuile(i,j) || existTopTuile(i,j) || existDownTuile(i,j)) {
				 if(existLeftTuile(i,j)) {
					 if(!t.sameBordWithLeft(plateau[i][j-1].getTuile())) {
						 return false;
					 }
				 }
				 if(existRightTuile(i,j)) {
					 if(!t.sameBordWithTitleRight(plateau[i][j+1].getTuile())) {
						 return false;
					 }
				 }
				 if(existTopTuile(i,j)) {
					 if(!t.sameBordWithTitleTop(plateau[i-1][j].getTuile())) {
						 return false;
					 }
				 }
				 if(existDownTuile(i,j)) {
					 if(!t.sameBordWithTitleDown(plateau[i+1][j].getTuile())) {
						 return false;
					 }
				 }
				 return true;
			 }else {
				 return false;
			 }
			
		}
		
		private boolean existLeftTuile(int i,int j) {
			if(j>0) {
				if(plateau[i][j-1].estOccupee()) {
					return true;
				}
			}
			return false;
		}
		private boolean existRightTuile(int i,int j) {
			if(j<72) {
				if(plateau[i][j+1].estOccupee()) {
					return true;
				}
			}
			return false;	
		}
		private boolean existTopTuile(int i,int j) {
			if(i>0) {
				if(plateau[i-1][j].estOccupee()) {
					return true;
				}
			}
			return false;
		}
		private boolean existDownTuile(int i,int j) {
			if(i<72) {
				if(plateau[i+1][j].estOccupee()) {
					return true;
				}
			}
			return false;
		}
		
		public static void main(String []args) throws IOException {
			Model test =new Model();
			
			System.out.println(test.Locationpossible);
			
		}
		public Tuile getCurrentTuile() {
			return this.CurrentTile;
		}
	


}
