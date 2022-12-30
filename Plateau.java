import java.util.ArrayList;

import Carcasonne.Paysage.Paysage;

public class Plateau {
	private int height;
	private int width;
	private Joueur []joueurs=new Joueur[4];
	private Case[][]cases;
	private Sac sac;
	private int nbrejoueur;
	private ArrayList<Tuile> tab =new ArrayList<>();
	   
	public Plateau(int h,int l,int nbrej,int nbrTuile,char jeu) {
		
		this.nbrejoueur=nbrej;
		//d => domino et c => carcasonne
		if(jeu=='d') {
			sac=new Sac(nbrTuile);
		}else {
			sac=new Sac();
		}
		this.height=h;
		this.width=l;
		this.cases=new Case[height][width];
		//initialisation des cases
		for(int i=0;i<height;i++) {
			for(int j=0;j<width;j++) {
				cases[i][j]=new Case();
			}
		}
		//une premiere Tuile est placé au milieu
		int mH=h/2;
		int ml=l/2;
		cases[mH][ml].PoserTuile(sac.pioche());
	}
	public void affichePlateau() {
		
		for(int i=1;i<=width;i++) {
			for(int j=0;j<12;j++) {
				if(j==6) {
					System.out.print(i);
					continue;
				}
				System.out.print(" ");
			}
		}
		System.out.println();
		this.printSeparatorLine();
		
		//affiche Score et infoJoueur
		int indice=0;
		String infoJoueur0=infoJoueur(0);
		String infoJoueur1=infoJoueur(1);
		String infoJoueur2=infoJoueur(2);
		String infoJoueur3=infoJoueur(3);
		String infoTuile="nombre de tuiles restante:"+this.sac.getSize();
		int maxlength=this.maxlengthString(infoJoueur0,infoJoueur1,infoJoueur2,infoJoueur3,infoTuile);
		System.out.print("   ");
		for(int i=0;i<maxlength+2;i++) {
			System.out.print("-");
		}	
	    System.out.println();
		
		for(int i=0;i<height;i++) {
			for(int x=0;x<5;x++) {
				if(x==2) {
					System.out.print((char)('A'+i)+"|");
				}else {
					System.out.print(" "+"|");
				}
				for(int j=0;j<width;j++) {
					if(cases[i][j].estOccupee()) {
						System.out.print(cases[i][j].xlineCaseToString(x));
					}else {
						printLineCaseVide();
					}
					System.out.print("|");	
				}
				//infoScore
				
				switch(indice) {
				case 0:System.out.print("  | "+infoJoueur0);
				ajouteSpace(maxlength-infoJoueur0.length()+1);
				System.out.print("|");
				indice++;break;
				case 1:System.out.print("  | "+infoJoueur1);
				ajouteSpace(maxlength-infoJoueur1.length()+1);
				System.out.print("|");
				indice++;break;
				case 2:System.out.print("  | "+infoJoueur2);
				ajouteSpace(maxlength-infoJoueur2.length()+1);
				System.out.print("|");
				indice++;break;
				case 3:System.out.print("  | "+infoJoueur3);
				ajouteSpace(maxlength-infoJoueur3.length()+1);
				System.out.print("|");
				indice++;break;
				case 4:System.out.print("  | "+infoTuile);
				ajouteSpace(maxlength-infoTuile.length()+1);
				System.out.print("|");
				indice++;break;
				}
				//
				System.out.println();
			}
			printSeparatorLine();
			if(i==0) {
				System.out.print("   ");
				for(int i1=0;i1<maxlength+2;i1++) {
			        System.out.print("-");
			    }
			}
			System.out.println();
			
		}
	}
	public void printLineCaseVide() {
		for(int i=0;i<11;i++) {
			System.out.print(" ");
		}
		
	}
	public void printSeparatorLine() {
		int bound=12*width+2;
		for(int i=0;i<bound;i++) {
			System.out.print("-");
		}	
	}
	public int getHeight() {
		return this.height;
	}
	public int getWidth() {
		return this.width;
	}
	public void poserTuile(int i,int j,Tuile t) {
		if(cases[i][j].occupee) {
			System.out.println("Case déjà occupé");
		}else {
			cases[i][j].PoserTuile(t);
			resizePlateau(i, j);
		}
		
	}
	// la methode estPosable verifie si la tuile a une correspondance bord à bord avec celles qui y sont déjà.
	 public boolean estPosable(int i,int j,Tuile t) {
		 if(existLeftTuile(i,j)||existRightTuile(i,j) || existTopTuile(i,j) || existDownTuile(i,j)) {
			 if(existLeftTuile(i,j)) {
				 if(!t.sameBordWithLeft(cases[i][j-1].getTuile())) {
					 return false;
				 }
			 }
			 if(existRightTuile(i,j)) {
				 if(!t.sameBordWithTitleRight(cases[i][j+1].getTuile())) {
					 return false;
				 }
			 }
			 if(existTopTuile(i,j)) {
				 if(!t.sameBordWithTitleTop(cases[i-1][j].getTuile())) {
					 return false;
				 }
			 }
			 if(existDownTuile(i,j)) {
				 if(!t.sameBordWithTitleDown(cases[i+1][j].getTuile())) {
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
			if(cases[i][j-1].estOccupee()) {
				return true;
			}
		}
		return false;
	}
	private boolean existRightTuile(int i,int j) {
		if(j<this.width-1) {
			if(cases[i][j+1].estOccupee()) {
				return true;
			}
		}
		return false;	
	}
	private boolean existTopTuile(int i,int j) {
		if(i>0) {
			if(cases[i-1][j].estOccupee()) {
				return true;
			}
		}
		return false;
	}
	private boolean existDownTuile(int i,int j) {
		if(i<this.height-1) {
			if(cases[i+1][j].estOccupee()) {
				return true;
			}
		}
		return false;
	}
	public Tuile piocher() {
		return sac.pioche();
	}

       public void abandonJeu() {
    	 System.exit(0);
    }
    
    public void abandonTuile(Tuile t) {
    	tab.add(t);
    }
    //i est le numero de ligne et j est numero de colonne
    public void resizePlateau(int i,int j) {
    	Case[][]plateau=null;
    	if(i==0 || i==this.height-1) {
    		this.height+=1;
    		plateau=new Case[height][width];
    		for(int x=0;x<this.height;x++) {
    			for(int y=0;y<this.width;y++) {
    				plateau[x][y]=new Case();
    			}
    		}
    		if(i==0) {
    			for(int x=0;x<this.height-1;x++) {
        			for(int y=0;y<this.width;y++) {
        				plateau[x+1][y]=this.cases[x][y];
        			}
        		}
    		}else {
    			for(int x=0;x<this.height-1;x++) {
        			for(int y=0;y<this.width;y++) {
        				plateau[x][y]=this.cases[x][y];
        			}
        		}
    		}
    		
    	}
    	if(j==0 || j==this.width-1) {
    		this.width+=1;
    		plateau=new Case[height][width];
    		for(int x=0;x<this.height;x++) {
    			for(int y=0;y<this.width;y++) {
    				plateau[x][y]=new Case();
    			}
    		}
    		if(j==0) {
    			for(int x=0;x<this.height;x++) {
        			for(int y=0;y<this.width-1;y++) {
        				plateau[x][y+1]=this.cases[x][y];
        			}
        		}
    		}else {
    			for(int x=0;x<this.height;x++) {
        			for(int y=0;y<this.width-1;y++) {
        				plateau[x][y]=this.cases[x][y];
        			}
        		}
    		}
    		
    	}
    	
		this.cases=plateau;
    }
    
      
    public int score(Tuile t,int i,int j) {
    	var tab=t.getTab();
    	if(tab[1][0] instanceof Paysage) {
    		return 0;
    	}
        if(i==0) {
    		i=1;
    	}
    	if(j==0) {
    		j=1;
    	}
    	int x=0;
		if(existLeftTuile(i,j)) {
			
			x=x+(int) tab[1][0]+(int) tab[2][0]+(int) tab[3][0];
		}

		if(existDownTuile(i,j)) {
			x=x+(int) tab[4][1]+(int) tab[4][2]+(int) tab[4][3];
		}

		if(existTopTuile(i,j)) {
			x=x+(int) tab[0][1]+(int) tab[0][2]+(int) tab[0][3];
		}
		if(existRightTuile(i,j)) {
			x=x+(int) tab[1][4]+(int) tab[2][4]+(int) tab[3][4];
		}
		return x;
	}
    public void setJoueur(Joueur j) {
    	for(int i=0;i<4;i++) {
    		if(joueurs[i]==null) {
    			this.joueurs[i]=j;
    			break;
    		}
    	}
    }
    public Sac getSac() {
    	return this.sac;
    }
    public Joueur []getJoueurs(){
    	return this.joueurs;
    }
    private String infoJoueur(int id) {
    	String st="";
    	if(this.joueurs[id]!=null) {
    		st+="Joueur "+joueurs[id].getId()+" : "+joueurs[id].getNom();
    		st+="  Score : "+this.joueurs[id].getScore();
    	}
    	return st;
    }
    private int maxlengthString(String ...strings) {
    	int max=0;
    	for(String st:strings) {
    		max=Math.max(max, st.length());
    	}
    	return max;
    }
    public void ajouteSpace(int n) {
    	for(int i=0;i<n;i++) {
    		System.out.print(" ");
    	}
    	
    }
    //Methode qui retourne la gagnante si y a egalité retourne null
    public Joueur joueurGagnante() {
    	Joueur g=joueurs[0];
    	//tester egalité
    	for(int i=0;i<this.nbrejoueur-1;i++) {
    		for(int j=i+1;j<this.nbrejoueur;j++) {
    			if(joueurs[i].getScore()==joueurs[j].getScore()) {
    				return null;
    			}
    		}
    	}
    	//pour tester la gagnante
    	for(int i=1;i<this.nbrejoueur;i++) {
    		if(g.getScore()<this.joueurs[i].getScore()) {
    			g=joueurs[i];
    		}
    	}
    	return g;
    	
    }
   
    public Case[][] getCases() {
		return cases;
	}
	
}
