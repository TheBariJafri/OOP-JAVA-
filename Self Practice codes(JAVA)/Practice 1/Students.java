class Students{
	int studentID;
	int completedCredits;
	String name;
	
	public void Display( ){
	System.out.println(studentID +" "+ name+" " +completedCredits  );
	}
	public int addCredits(int nex)
	{
		completedCredits= nex + completedCredits;
		return completedCredits;
	} 
	public int remainingCredits(int degreeCredits)
	{
		int remaining=degreeCredits - completedCredits;
		return remaining;
	}

	public String summary()
	{
		String brief=" Name : " + name + " ID : "+ studentID + " Credits : " + completedCredits;
		return brief;
	}
	public void enroll(String courseCode){
		System.out.println(courseCode);
		
	}
	public void enroll(String courseCode,int section)
	{
		System.out.println(courseCode +" " + section);	
	}
	public void enroll(int code)
	{
		System.out.println(code);	
	}
	

	public void PassingIntoTempVariable(int completedCredits){
		int total =completedCredits;
		total=5;
		}

			
}