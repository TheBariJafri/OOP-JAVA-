class Students{
	int studentID;
	String name;
	int completedCredits;
	
	public void sum(int add)
	{
		int temporary = add + completedCredits;
		System.out.println("1 : " + temporary);

	}
	
	public void sum (int adv , String n)
	{
		int temporary = adv + completedCredits;
		System.out.println("2: " + temporary + n);
	}

}