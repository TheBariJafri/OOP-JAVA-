public class Equipment{
	private String equipmentId;
	private int conditionScore;	
	private boolean IsAvailable;

	public Equipment(String equipmentId,int conditionScore,boolean IsAvailable)
	{
		this.equipmentId=equipmentId;
		this.conditionScore=conditionScore;
		this.IsAvailable=IsAvailable;
	}
	
	public Equipment(Equipment other)
	{
		this(other.equipmentId,other.conditionScore,true);	
	}
	public boolean setCondition(int conditionScore)
	{
		if(condition < 0 || condition > 100)
		{
			return false;
		}
		else
		{
			this.conditionScore=conditionScore;
			return true;
		}
	}
	public boolean tryBorrow(boolean IsAvailable)
	{
		if(IsAvailable)
		{	IsAvailable = false; 
				return true;	}
	else
		{ 
				return false;	}
		
	}

}