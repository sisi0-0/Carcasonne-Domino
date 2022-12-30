import java.util.Scanner;

public class Test {
	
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
		int line=0;
		int column=0;
		String name="";
		String rp="";
		String rp2="";
		Robot r;
		
	
		boolean rpR=false;
		
	
		
		int indicejoueur=0;
		int nbrejoueur=0;
		int nbreTuile=1;
		Scanner sc=new Scanner(System.in);
		System.out.println("Le nombre de joueur(entrer un nombre entre 1 (avec IA) et 4)?");
		nbrejoueur=sc.nextInt();
		System.out.println("Le nombre de Tuile?");
		nbreTuile=sc.nextInt();
		
		
		Plateau p=new Plateau(3,3,nbrejoueur,nbreTuile,'d');
		Joueur joueurCourant=null;
		
		
		if(nbrejoueur==1) {
			nbrejoueur=2;
			p.setJoueur(new Robot(0));
			System.out.println("Entrer le nom de Player "+1+" :");
			name=sc.next();
			p.setJoueur(new Humain(name,1));
		}
			else {
			for(int i=1;i<nbrejoueur+1;i++) {
				System.out.println("Entrer le nom de Player "+i+" :");
				name=sc.next();
				p.setJoueur(new Humain(name,i));
			}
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
		    
		    
		    if(joueurCourant instanceof Robot) {
	    		rpR=((Robot) joueurCourant).estPosableR(p, tmp);
		    	if(rpR==true) {
		    		((Robot) joueurCourant).PoserTuileR(p, tmp);
		    		rpR=false;
		    		joueurCourant.incrementeScore(p.score(tmp,line,column)); 
		    		
		    	}else {
		    		rpR=false;
		    		
		    		((Robot) joueurCourant).Jeter(p,tmp);
		    		
		    		
		    	}
		    	indicejoueur=(indicejoueur+1)%nbrejoueur;
		    
		    	
					
		    	
	    	
		    }
	
		    	
		    
		    while(!action) {
		    	  if(joueurCourant instanceof Robot) {
			    		rpR=((Robot) joueurCourant).estPosableR(p, tmp);
				    	if(rpR==true) {
				    		
				    		((Robot) joueurCourant).PoserTuileR(p,tmp);
				    		rpR=false;
				    		action=true;
				    		joueurCourant.incrementeScore(p.score(tmp,line,column)); 
				    		
				    	}else {
				    		rpR=false;
				    		action=true;
				    		((Robot) joueurCourant).Jeter(p,tmp);
				    		
				    		
				    	}
				    	indicejoueur=(indicejoueur+1)%nbrejoueur;
				    
				    	
							
		    	  }
			    	
				    
		    	  if(joueurCourant instanceof Humain) {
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
			if(g.getNom()==null) {
				System.out.println("FIN DU JEU, Gagnante: Robot ");
			}
			System.out.println("FIN DU JEU, Gagnante: "+g.getNom());
		}
		
		
		sc.close();

		
		
		
		//test pour lesmethode SameBord*();
		/*Integer [][]tab1=new Integer[5][5];
		//coté haut
		tab1[0][1]=0;
		tab1[0][2]=2;
		tab1[0][3]=3;
		//coté bas
		tab1[4][1]=2;
		tab1[4][2]=0;
		tab1[4][3]=4;
		//coté gauche
		tab1[1][0]=0;
		tab1[2][0]=0;
		tab1[3][0]=3;
		//coté droite
		tab1[1][4]=1;
		tab1[2][4]=1;
		tab1[3][4]=4;		
		Tuile <Integer>t=new Tuile<Integer>(tab1);
		Integer [][]tab2=new Integer[5][5];
		//coté gauche
		tab2[1][0]=0;
		tab2[2][0]=2;
		tab2[3][0]=3;
		Tuile <Integer>t2=new Tuile<Integer>(tab2);
		Integer [][]tab3=new Integer[5][5];
		//coté gauche
		tab3[0][1]=4;
		tab3[0][2]=1;
		tab3[0][3]=1;
		Tuile <Integer>t3=new Tuile<Integer>(tab3);
		System.out.println(t);
		//t.tournerDroite();
		t.tournerGauche();
		System.out.println(t);
		//Si t2 est situé de côté droite de t1 sur le plateau
		System.out.println(tab1[0][1]);
		System.out.println(tab2[1][0]);*/

	}

}
