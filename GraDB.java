import java.util.ArrayList;

public class GraDB {
	  private ArrayList<Graphic> aGraList= new ArrayList<Graphic>();
	  private int counter;
	  public GraDB() {
		  counter = 0;
	  }
	  public void entryG(Graphic g) {
		 aGraList.add(g);
	 }
	  public Graphic getNextEntry() {
		  if(counter<aGraList.size()) {
			  counter++;
			  return aGraList.get(counter-1);
		  }else
			  return null;
	  }
	  public void reset() {
		  counter = 0;
	  }
}
