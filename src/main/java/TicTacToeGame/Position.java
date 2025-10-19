package TicTacToeGame;

public class Position {
    public int row;
    public int column;

    public Position(int row, int column){
        this.row = row;
        this.column = column;
    }

    public Position getPosition(){
        return this;
    }

    public void setPosition(int row , int column){
        this.row = row;
        this.column = column;
    }

    @Override
    public String toString() {
        return "(" + row + ", " + column + ")";
    }


    @Override
    public int hashCode() {
        return 31*this.row + this.column;
    }

    @Override
    public boolean equals(Object obj){
        if(obj == this) return true;
        else if(!(obj instanceof Position)) return false;
        else{
            Position current = ((Position) obj);
            return current.column == this.column && current.row == this.row;
        }
    }
}
