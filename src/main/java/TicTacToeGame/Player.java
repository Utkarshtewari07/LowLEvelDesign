package TicTacToeGame;

public class Player {
    private Symbol symbol;
    private PlayerStrategy playerStrategy;

    public Player(Symbol symbol, PlayerStrategy playerStrategy){
        this.playerStrategy= playerStrategy;
        this.symbol= symbol;
    }

    public Symbol getSymbol(){
        return this.symbol;
    }

    public PlayerStrategy getPlayerStrategy(){
        return this.playerStrategy;
    }
}
