public class Test{
	public static void main(String args[])
{
	System.out.println(" APPLICATION MAX NUMBER");
	
	findMax obj1=new findMax();
	System.out.println("Max number is : " + obj1.max(4,5));

	findMax obj2=new findMax();
	System.out.println("Max number is : " + obj2.max(4.44,5.10));

	findMax obj3=new findMax();
	System.out.println("Max  is : " + obj3.max("King","Ahmad"));
}

}