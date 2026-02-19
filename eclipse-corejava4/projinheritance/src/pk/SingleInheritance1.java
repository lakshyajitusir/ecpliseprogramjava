package pk;
class P   // P parenet/base/super class
{
	void f1()
	{
		System.out.println("f1 method ");
	}
}
class C extends P   // C child/derive/sub class
{
	void f2()
	{
		System.out.println("f2 method ");
	}
}
//driver class
public class SingleInheritance1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      P ob=new P();
      ob.f1();
      //ob.f2(); error
      C obj=new C();
      obj.f1();
      obj.f2();
     
	}
}
