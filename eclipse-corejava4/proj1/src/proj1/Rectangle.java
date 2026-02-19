package proj1;

public class Rectangle {
   private int length,breadth;

public Rectangle() {
	super();
	// TODO Auto-generated constructor stub
}
void show()
{
	System.out.println("length="+length);
	System.out.println("breadth="+breadth);
}
void update(int length,int breadth)
{
	this.length=length;
	this.breadth=breadth;
}
public int getLength() {
	return length;
}

public void setLength(int length) {
	this.length = length;
}

public int getBreadth() {
	return breadth;
}

public void setBreadth(int breadth) {
	this.breadth = breadth;
}
void area()
{
	System.out.println("area of rectangle="+length*breadth);
}
int perimeter()
{
	return 2*(length+breadth);
}
   
}
