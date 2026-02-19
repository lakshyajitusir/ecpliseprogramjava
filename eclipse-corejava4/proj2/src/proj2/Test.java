package proj2;

public class Test {
	int x;
    int y;  //non static variable/memeber   //object variable data//instance variable 
    static int z;
	public static void main(String[] args) {
		System.out.println(z);
		Test t=new Test();
	System.out.println(t.x+" "+t.y+" "+t.z);
	Test t1=new Test();
	System.out.println(t1.x+" "+t1.y+" "+t1.z);
	t.x=10;
	t.y=20;
	t1.x=30;
	t1.y=40;
	t.z=40;
	t1.z=50;
	System.out.println(t.x+" "+t.y+" "+t.z);
	System.out.println(t1.x+" "+t1.y+" "+t1.z);
	}
	 
}
