package ChessGame;

public class ChessGameMainClass {

    public static void main(String[] args) {
        // Create players
        Player player1 = new Player("Player1", true); // White
        Player player2 = new Player("Player2", false); // Black
        // Initialize game
        ChessGame chessGame = new ChessGame(player1, player2);
        // Start the game
        chessGame.start();
    }
}
