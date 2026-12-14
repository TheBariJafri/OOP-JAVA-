public class Student extends Person{
	private String regNo;
	
	public Student(String name, String regNo){
		super(name);	
		this.regNo = regNo;
	
	}
	@Override
	public void introduce(){
		System.out.println("Student: " + getName() + "Registration Number:" + "(" +regNo+ ")"  );
		
	}
	public void Study(){
		System.out.println(getName() + " is studying OOP");
	}
}