public class Plateau {
	int hauteur;
	int largeur;
	Joueur []joueurs=new Joueur[4];
	Case[][]cases;
	Sac sac=new Sac(10);
	public Plateau(int h,int l) {
		this.hauteur=h;
		this.largeur=l;
		this.cases=new Case[hauteur][largeur];
		//initialisation des cases
		for(int i=0;i<hauteur;i++) {
			for(int j=0;j<largeur;j++) {
				cases[i][j]=new Case();
			}
		}
		//une premiere Tuile est placé au milieu
		int mH=h/2;
		int ml=l/2;
		cases[mH][ml].PoserTuile(sac.pioche());
	}
	public void affichePlateau() {
		
		for(int i=1;i<=largeur;i++) {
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
		
		for(int i=0;i<hauteur;i++) {
			for(int x=0;x<5;x++) {
				if(x==2) {
					System.out.print((char)('A'+i)+"|");
				}else {
					System.out.print(" "+"|");
				}
				for(int j=0;j<largeur;j++) {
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
		int bound=12*largeur+2;
		for(int i=0;i<bound;i++) {
			System.out.print("-");
		}
		System.out.println();	
	}

	
}
