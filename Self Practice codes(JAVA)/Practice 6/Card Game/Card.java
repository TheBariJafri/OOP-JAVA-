public class Card{
	private final String SUIT;
	private final String RANK;
	
	Card(String SUIT,String RANK){
	this.SUIT=SUIT;
	this.RANK=RANK;
	}
	public String getRank()
	{
		return RANK;
	}
	public String getSuit()
	{
		return SUIT;
	}
	public String toString()
	{
		return RANK + "of" + SUIT;
	}
}
