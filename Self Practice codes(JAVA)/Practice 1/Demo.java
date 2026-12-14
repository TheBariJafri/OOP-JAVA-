public class Demo{
	public static void main(String[] args) {
	Students s1=new Students();
	Students s2=new Students();
	Students s3=new Students();
	int degreeCredits=130;
	s1.studentID=117;
	s1.name = "Romman Reigns";
	s1.completedCredits=16;
	s2.studentID=113;
	s2.name = "Penta El Ciedo Meido";
	s2.completedCredits=14;
	s3.studentID=116;
	s3.name = "LA Knight";
	s3.completedCredits=12;
	
	s1.Display();
	s2.Display();
	s3.Display();
	
	s1.addCredits(3);
	s1.Display();
	s2.Display();
	s3.Display();
	System.out.println(s1.summary());
	System.out.println(s2.remainingCredits(degreeCredits));

	s1.enroll("CEEASSEE 241");
	s2.enroll("CEEASSEE 241",3);
	s3.enroll(241);
		

	s1.PassingIntoTempVariable(s1.completedCredits);
	System.out.println("After calling the method the value of completed credits is : " + s1.completedCredits);
	
}
}