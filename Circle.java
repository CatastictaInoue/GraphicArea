
public class Circle extends Graphic{
	private int aRadious=0;
	public Circle(String col,int radious) {
		super(col);
		if(radious>=0)
			aRadious = radious;
		else
			aRadious = 0;
	}
	public int getArea() {
		return aRadious*aRadious*3;
	}
}
