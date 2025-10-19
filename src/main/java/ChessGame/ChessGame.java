package ChessGame;

import java.util.ArrayList;

public class ChessGame {

    Board board;
    Player player1;
    Player player2;
    GameState currState;
    boolean isWhiteTurn;
    private ArrayList<Move> gameLog;

    public ChessGame(Player player1, Player player2){
        this.board = new Board();
        this.player1 = player1;
        this.player2 = player2;
        this.currState = GameState.ACTIVE;
        this.isWhiteTurn = true;
        this.gameLog = new ArrayList<>();
    }

    public void start(){

        if(this.currState == GameState.ACTIVE){

        }


    }
}
