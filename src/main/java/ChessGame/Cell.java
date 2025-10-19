package ChessGame;

import ChessGame.Pieces.Pieces;

public class Cell {
    int row;
    int column;
    Pieces piece;

    public Cell(int row, int column, Pieces piece){
        this.column= column;
        this.row = row;
        this.piece= piece;
    }

    public Pieces getPiece(){
        return this.piece;
    }

    public void setPiece(Pieces piece){
        this.piece = piece;
    }
}
