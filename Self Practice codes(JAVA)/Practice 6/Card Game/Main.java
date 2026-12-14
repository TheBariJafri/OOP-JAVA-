public class Main {
    public static void main(String[] args) {
        Player[] players = {
            new Player("DINERO"),
            new Player("SLIPPY"),
            new Player("UNIDENTIFIED FLYING OBJECT")
        };

         Game game = new Game(players);

        System.out.println("Remaining before deal: " + game.getRemainingCards());

        game.deckShuffle();
        game.dealInitialCards();
        game.showPlayerCards();

        System.out.println("Remaining after deal: " + game.getRemainingCards());
    }
}