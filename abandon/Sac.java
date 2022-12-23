package abandon;
import java.util.ArrayList;

public class Sac {
	ArrayList<Tuile> tab =new ArrayList<>();
	
	int[][] t;
	
	public Sac(int x) {
		
		ajtTuile(x);
	}
	
	
	public Sac() {// sans argument
		
		
	}
	
	
	public void ajtTuile(int x) {
		for(int i=0;i<x;i++) {
			tab.add(i, new Tuile());
		}
		
		
	}
	
	public Tuile piocher() {
		Tuile t= tab.get(0);
		tab.remove(0);
		return t;
	}
	
	
}