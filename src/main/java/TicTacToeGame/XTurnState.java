package TicTacToeGame;

public class XTurnState implements GameState{

    public void next(GameContext context, Player currPlayer, boolean hasWon){
        if(hasWon){
            context.setState(currPlayer.getSymbol() == Symbol.X ? new XWinState() : new OWinState());
        }
        else{
            context.setState(new OTurnState());
        }


    }

    public boolean isGameOver(){
        return false;
    }
}
