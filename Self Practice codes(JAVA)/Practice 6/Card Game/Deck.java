import java.util.Random;
public class Deck{
	Card[] cards;
	String[] suits={"Spades", "Clubs", "Diamonds", "Hearts"};
	String[] ranks={"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};
	int nextCard=0;
	
	public Deck(){
		cards=new Card[52];
		int index=0;
		for(int i=0;i<suits.length;i++)
			{
				for(int j=0;j<ranks.length;j++)
					{
						cards[index++]=new Card(suits[i],ranks[j]);	
					}
			}
	
	}
	public void shuffle(){
		Random ran=new Random();
		for(int i=0;i<100000;i++)
			{
				int a = ran.nextInt(cards.length);
        			int b = ran.nextInt(cards.length);
       				Card temp = cards[a];
				cards[a] = cards[b];
        			cards[b] = temp;
			
			}			
		nextCard=0;
	}
	
	public Card dealCard(){
		if(nextCard>=cards.length)
			return null;
		Card card=cards[nextCard++];	
		return card;
	}	
	public int remainingCards(){
		return cards.length-nextCard;
	}
}
