package ChessGame;

public class Player {
    private String name;
    private boolean isWhiteSide = false;

    public Player(String name, boolean isWhiteSide){
        this.name = name;
        this.isWhiteSide = isWhiteSide;
    }

    public String getName(){
        return this.name;
    }

    public boolean isWhiteSide(){
        return this.isWhiteSide;
    }
}
