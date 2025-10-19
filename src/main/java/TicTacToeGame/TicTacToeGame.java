package TicTacToeGame;

public class TicTacToeGame  implements BoardGames{
    Board board;
    Player player1;
    Player player2;
    Player currPlayer;
    GameContext gameContext;

    public TicTacToeGame(Player p1, Player p2, int row , int column){
        this.board = new Board(row, column);
        this.player1 = p1;
        this.player2 = p2;
        this.currPlayer = p1; // X move player
        this.gameContext = new GameContext();
    }

    public void play(){
        System.out.println("Game Started");
        do{
            Position move = currPlayer.getPlayerStrategy().makeMove(board);
            board.makeMove(move,currPlayer.getSymbol());
            boolean isGameOver = board.checkGameState(gameContext,currPlayer);
            if(isGameOver) break;
            switchPlayer();
            // Current player will make the move
        }while(!gameContext.isGameOver());
        announceResult();
    }

    private void switchPlayer() {
        currPlayer = (currPlayer == player1) ? player2 : player1;
    }

    private void announceResult() {
        GameState state = gameContext.getCurrentState();
        if (state instanceof XWinState) {
            System.out.println("Player X wins!");
        } else if (state instanceof OWinState) {
            System.out.println("Player O wins!");
        } else {
            System.out.println("It's a draw!");
        }
    }
}
