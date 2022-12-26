import java.util.ArrayList;

public class Plateau {
	int height;
	int width;
	Joueur []joueurs=new Joueur[4];
	Case[][]cases;
	Sac sac;
	   ArrayList<Tuile> tab =new ArrayList<>();
	   
	public Plateau(int h,int l) {
		sac=new Sac(10);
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
				System.out.println();
			}
			printSeparatorLine();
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
		System.out.println();	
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
    	sac.sac.remove(t);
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
        if(i==0) {
    		i=1;
    	}
    	if(j==0) {
    		j=1;
    	}
    	int x=0;
		if(existLeftTuile(i,j)) {
			x=x+(int) t.tab[1][0]+(int) t.tab[2][0]+(int) t.tab[3][0];
		}

		if(existDownTuile(i,j)) {
			x=x+(int) t.tab[4][1]+(int) t.tab[4][2]+(int) t.tab[4][3];
		}

		if(existTopTuile(i,j)) {
			x=x+(int) t.tab[0][1]+(int) t.tab[0][2]+(int) t.tab[0][3];
		}
		if(existRightTuile(i,j)) {
			x=x+(int) t.tab[1][4]+(int) t.tab[2][4]+(int) t.tab[3][4];
		}
		return x;
	}
	
}
