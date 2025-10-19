package ChessGame.Pieces;

public abstract class Pieces {
    boolean isWhite;
    boolean isKilled = false;

    public Pieces(boolean isWhite){
        this.isWhite = isWhite;
    }

    public void setIsKilled(boolean isKilled){
        this.isKilled = isKilled;
    }

    public boolean isWhite(){
        return this.isWhite;
    }
    // Will contain move method --> Strategy Pattern
}
