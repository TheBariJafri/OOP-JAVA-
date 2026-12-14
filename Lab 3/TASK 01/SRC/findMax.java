public class findMax{
	

	public int max(int num1,int num2)
	{
		int result=0;
		if (num1>num2)
			result=num1;
		else if (num2>num1)
		{
			result=num2;
		}
		return result;

	}
	
	public double max(double num1,double num2)
	{
		double res=0;
		if (num1>num2)
			res=num1;
		else if (num2>num1)
		{
			res=num2;
		}
		return res;
	public String max(String num1,String num2)
	{
		String result="";
		if (num2.compareTo (num1)<num1.compareTo (num2))
			result=num1;
		else
			result=num2;


		return result;

	}

	
	}	
	
	

}