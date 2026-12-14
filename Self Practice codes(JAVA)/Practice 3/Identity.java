public class Identity{
	private String name;	
	private int age;
	private String City;
	private String Email;
	private Date mydate;
	
	public Identity(String name,Date mydate,int age, String City, String Email){
	this.name=name;
	this.mydate=mydate;
	this.age=age;
	this.City=City;
	this.Email=Email;
}
	public Identity()
{
	
	this("UFO",new Date(0,0,0000),3312,"The Void","@I SAW UFO.NET");

}
	public void Display()
{
    System.out.println("Name: " + name);
    System.out.printf("DOB: %02d/%02d/%04d%n", mydate.getDate(), mydate.getMonth(), mydate.getYear());
    System.out.println("Age: " + age);
    System.out.println("City: " + City);
    System.out.println("Mail: " + Email);
    System.out.println("");
}
}
