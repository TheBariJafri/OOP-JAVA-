public class Demo{
	public static void main(String[] args) {
	Students s1= new Students(); 
	Students s2= new Students();
	
	s1.name="King";
	s1.completedCredits=16;
	s1.studentID=117;
	s2.name="Kane";
	s2.completedCredits=14;
	s2.studentID=114;
	 
	s1.sum(16);
	s2.sum(14,"Kane");
	
}
}