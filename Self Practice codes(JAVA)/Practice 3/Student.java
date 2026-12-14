public class Student{
	private String name;
	private String id;
	private String Email;

	public Student(String name,String id,String Email){

	this.name=name;
	this.id=id;	
	this.Email=Email;

	}
	public Student()

	{
		this("UFO","DEPLETE ME ASAP","I SAW UFO.NET");
	}

	public Student(Student other){
		
		this.name=other.name;
		this.id=other.id;
		this.Email=other.Email;

	}
	public void Display(){
		System.out.println("Name: "+ name);
		System.out.println("ID: "+ id);
		System.out.println("Mail: "+ Email);
	
	}
}