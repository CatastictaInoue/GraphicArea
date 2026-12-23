
public class Line extends Graphic{
	private int aLength = 0;
	public Line(String col,int len) {
		super(col);
		if(len>=0)
			aLength = len;
		else
			aLength = 0;
	}
}
