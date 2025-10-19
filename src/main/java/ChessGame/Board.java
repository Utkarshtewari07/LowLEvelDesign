package ChessGame;

public class Board {
    Cell[][] cells;

    public Board(){
        this.cells = new Cell[8][8];
        // Intialising the Board
        for (int i = 0; i < 8; i++)
            for (int j = 0; j < 8; j++)
                cells[i][j] = new Cell(i, j, null);
    }
}
