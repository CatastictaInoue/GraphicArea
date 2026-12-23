
public class Main {
	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		GraDB gdb = new GraDB();
		Graphic gra;
		int totalArea =0;
		Graphic g1 = new Rectangle("White",3,4);
		gdb.entryG(g1);
		Rectangle r1 = new Rectangle("Green",10,20);
		gdb.entryG(r1);
		Graphic g3 = new Circle("Blue",10);
		gdb.entryG(g3);
		Line l1 = new Line("Pink",100);
		gdb.entryG(l1);
		System.out.println("L1 color is " + l1.getColor() + ".\n");
		for(gra=gdb.getNextEntry();gra!=null;gra=gdb.getNextEntry()) {
			totalArea += gra.getArea();
		}
		System.out.println("Total Area is "+totalArea+ ".\n");
	}

}
