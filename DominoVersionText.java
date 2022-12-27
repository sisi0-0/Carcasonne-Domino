import java.util.Scanner;

public class DominoVersionText {
	public static boolean estbonneformat(String s) {
		boolean c=Character.isLetter(s.charAt(0));
		if(s.length()<2) {
			return false;
		}
		for(int i=1;i<s.length();i++) {
			if(!Character.isDigit(s.charAt(i))) {
				c=c&&false;
			}
		}
		return c;
	}
	public static boolean bonneIntervalle(int line,int column,int height,int width) {
		if(line<height && line>=0 &&column<width && column>=0) {
			return true;
		}
		return false;	
	}
	
	
	public static void main(String []args) {
		Tuile tmp;
		int line;
		int column;
		String name="";
		String rp="";
		String rp2="";
		int x=0;
		int indicejoueur=0;
		int nbrejoueur=0;
		int nbreTuile=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Le nombre de joueur(entrer un nombre entre 1 et 4)?");
		nbrejoueur=sc.nextInt();
		System.out.println("Le nombre de Tuile?");
		nbreTuile=sc.nextInt();
		Plateau p=new Plateau(3,3,nbrejoueur,nbreTuile,'d');
		Joueur joueurCourant=null;
		for(int i=0;i<nbrejoueur;i++) {
			System.out.print("Entrer le nom de Player"+i+": ");
			name=sc.next();
			p.setJoueur(new Joueur(name,i));
		}
		
		while(p.getSac().getSize()!=0) {
			p.affichePlateau();
			tmp=p.piocher();
			joueurCourant=p.getJoueurs()[indicejoueur];
			System.out.println("Tour de Joueur "+joueurCourant.getId()+" nom: "+joueurCourant.getNom());
		/*	System.out.println("Votre score est de : "+joueurCourant.getScore());
		    System.out.println("Votre Tuile:");*/
		    System.out.println(tmp);
		    boolean action=false;
		    while(!action) {
		    	System.out.println("Entrez le numéro d'action que vous souhaitez faire: ");
				System.out.println("(1)Poser (2)Jeter (3) TournerTuileGauche (4) TournerTuileDroite (5) Abandonner");
				rp=sc.next();
		    	if(rp.equals(""+3)) {
					tmp.tournerGauche();
					System.out.println(tmp);
					rp="";
				}
				if(rp.equals(""+4)) {
					tmp.tournerDroite();
					System.out.println(tmp);
					rp="";
				}
				while(rp.equals("1")) {
					System.out.println("Entrez la position que vous souhaite poser votre tuile (ex: A1 pour désigner premier ligne et premier colonne):");
					System.out.println("Ou entrez Q pour retourner au précédent");
					rp2=sc.next();
					if(estbonneformat(rp2)) {
						line=Character.toUpperCase(rp2.charAt(0))-65;
						column=Integer.valueOf(rp2.substring(1))-1;
						if(bonneIntervalle(line,column,p.getHeight(),p.getWidth())) {	
							if(p.estPosable(line, column, tmp)) {
								p.poserTuile(line, column, tmp);
								action=true;
								rp="";
								joueurCourant.incrementeScore(p.score(tmp,line,column));    	
							}else {
								System.out.println("Erreur, la tuile ne peut pas être poser ici");
								System.out.println();
							}
						}else {
							System.out.println("la position n'existe pas");
						}
					}else {
						if(rp2.equals("q") || rp2.equals("Q")) {
							rp="";
						}else {
							System.out.println("pas le bon format");
						}
						
					}
				
				}
				if(rp.equals("2")) {
					rp="";
					action=true;
					p.abandonTuile(tmp);
				}
				
				if(rp.equals("5")) {
					System.out.println();
					System.out.println("FIN DU JEU, VOUS AVEZ PERDU !");
					p.abandonJeu();
					
				}
				
				
		    }
		    indicejoueur=(indicejoueur+1)%nbrejoueur;
			action=false;
		}
		System.out.println("");
		Joueur g=p.joueurGagnante();
		// si g==null egalité
		if(g==null) {
			System.out.println("FIN DU JEU, Egalite!");
		}else {
			System.out.println("FIN DU JEU, Gagnante: "+g.getNom());
		}
	}

}
