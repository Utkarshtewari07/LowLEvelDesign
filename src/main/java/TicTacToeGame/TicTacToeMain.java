package TicTacToeGame;

public class TicTacToeMain {



    public static void main(String[] args) {
        // Create players (curr use case)/ List of players(For extensibility feature)
        Player p1 = new Player(Symbol.X, new HumanStrategy("p1"));
        Player p2 = new Player(Symbol.O, new HumanStrategy("p2"));

        TicTacToeGame ticTacToeGame = new TicTacToeGame(p1,p2,3,3);
        ticTacToeGame.play();
    }
}
