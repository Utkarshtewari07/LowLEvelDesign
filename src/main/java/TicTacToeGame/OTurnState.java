package TicTacToeGame;

public class OTurnState implements GameState {
    public void next(GameContext context, Player currPlayer, boolean hasWon){
        if(hasWon){
            context.setState(currPlayer.getSymbol() == Symbol.O ? new OWinState() : new XWinState());
        }
        else{
            context.setState(new XTurnState());
        }


    }

    public boolean isGameOver(){
        return false;
    }
}
