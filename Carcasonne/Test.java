package Carcasonne;

public class Test {
	public static void main(String []args) {
		Sac sac=new Sac();
		Tuile tmp=sac.pioche();
		System.out.println(tmp.toSring());
		tmp.tournerGauche();
		System.out.println(tmp.toSring());
		//tmp.tournerGauche();
		tmp.tournerDroite();
		System.out.println(tmp.toSring());
		
	}

}
