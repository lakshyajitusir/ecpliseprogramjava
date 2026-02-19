package proj1;

public class RectangleTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Rectangle r=new Rectangle();
       r.setLength(10);
       r.setBreadth(25);
       r.setBreadth(20);
       System.out.println("length="+r.getLength());
       System.out.println("breadth="+r.getBreadth());
       r.area();
       
	}

}
