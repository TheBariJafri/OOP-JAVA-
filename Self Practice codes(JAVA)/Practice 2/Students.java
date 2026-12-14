public class Students{
	private String name;
	private double GPA;
	private String regID;

	public Students(){
	this("UFO",0.0,"DEFAULT ID");
	}
	public Students(String name)
	{
		this(name,0.0,"DEFAULT ID");
	}
	
	public Students(String name, double GPA,String regID)
	{
		this.name=name;
		this.GPA=GPA;
		this.regID=regID;
	}

	public void Display()
	{
		System.out.println("NAME : " +name);
		System.out.println("GPA : " +GPA);
		System.out.println("ID : " +regID);
		System.out.println("");		

	}
}