
public class Rectangle extends Graphic {
  private int aHeight = 0;
  private int aWidth = 0;
  public Rectangle(String col,int h, int w) {
	  super(col);
	  aHeight = h>=0 ? h:0;
	  aWidth = w>=0 ? w:0;
  }
  public int getArea() {
	  return aHeight*aWidth;
  }
}
