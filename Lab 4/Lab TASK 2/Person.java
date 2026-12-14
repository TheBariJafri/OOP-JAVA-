public class Person{
	private String id;
	private String name;
	private String DOB;
	private String Email;
	private String City;
	private String StudentID;
	
	public Person(String id, String name, String DOB)
	{
		this(id,name,DOB,"DEFAULT EMAIL","DEFAULT CITY");
	}
	public Person(String id, String name, String DOB, String Email)
	{
		this(id,name, DOB,Email,"Default CITY");
	}
	


	public Person(String id, String name, String DOB, String Email, String City)
	{
		this.id=id;
		this.name=name;
		this.DOB=DOB;
		this.Email=Email;
		this.City=City;

	}
	

	public void Display()
	{
		System.out.println("ID : "+ id);
		System.out.println("NAME : "+ name);
		System.out.println("DOB : "+ DOB);
		System.out.println("Email : "+ Email);
		System.out.println("City : "+ City);
		System.out.println(" ");

	}
}
