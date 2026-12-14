public class Game{
	private Player[] players;
	private Deck deck;
	
	public Game(Player[] players){
		this.players=players;
		this.deck=new Deck();	
	}
	public void deckShuffle(){
		deck.shuffle();
	}
	public void dealInitialCards(){
		int round=5;
		for(int i =0;i<round;i++)
			{
				for(int j=0;j<players.length;j++)
					{
						Card card =deck.dealCard();
						if (card !=null)
							{
								players[j].receiveCard(card);
							}
					}
			}
	}
	public void showPlayerCards(){
		for(int i=0;i<players.length;i++){
			players[i].showHand();
			System.out.println("<===============||===============>");
		}
	}
	public int getRemainingCards() {
        return deck.remainingCards();
    	}
}