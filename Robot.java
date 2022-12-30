public class Robot extends Joueur{
	
	public Robot(int id) {
		super(id);
		// TODO Auto-generated constructor stub
	}



	int i;
	int j;
	String s="";
	
	
	public boolean estPosableR(Plateau p,Tuile t) {
			for(int i=0;i<p.getHeight();i++) {
				for(int j=0;j<p.getWidth();j++) {
					if(!p.getCases()[i][j].occupee) {
						if(p.estPosable(i, j, t)) {
							this.i=i;
							this.j=j;
							return true;
						
						}
						
					}
				}
			}
				
		return false;
	}
	
	
	
	public void PoserTuileR(Plateau p,Tuile t) {
		if(estPosableR(p,t)) {
			p.poserTuile(i, j, t);
		}
	}
	
	
	
	/*public String position(Plateau p) {
		String s="";
		int[] ligne=new int[p.getWidth()];
		char[] colonne=new char[p.getHeight()];
		for(int i=0;i<p.getHeight();i++) {
			ligne[i]=i;
		}
		char a ='A';
		for(int i=0;i<p.getWidth();i++) {
			colonne[i]=a;
			a++;
		}
		s=s+colonne[this.j]+ligne[this.i];
		return s;
		
		
		
	}*/
	
	public void Jeter(Plateau p,Tuile t) {
		p.abandonTuile(t);
	}
	
	
	
	
	
}