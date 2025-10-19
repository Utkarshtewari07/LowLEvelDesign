package TicTacToeGame;

public class Board {
    int row;
    int column;
    Symbol[][] grid;

    public Board(int row, int column){
        this.row = row;
        this.column = column;
        this.grid = new Symbol[row][column];
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                grid[i][j] = Symbol.EMPTY;
            }
        }
    }

    public int getRow(){
        return this.row;
    }

    public int getColumn(){
        return this.column;
    }

    public boolean checkIsValidMove(int currRow, int currColumn){
        return currRow >= 0 && currRow <= row && currColumn >= 0 && currColumn <= column && grid[currRow][currColumn] == Symbol.EMPTY;
    }

    public void makeMove(Position pos, Symbol symbol) {
        grid[pos.row][pos.column] = symbol;
    }

    public boolean checkGameState(GameContext context, Player currentPlayer) {
        for (int i = 0; i < row; i++) {
            if (grid[i][0] != Symbol.EMPTY && isWinningLine(grid[i])) {
                context.next(currentPlayer, true);
                return true;
            }
        }
        for (int i = 0; i < column; i++) {
            Symbol[] column = new Symbol[row];
            for (int j = 0; j < row; j++) {
                column[j] = grid[j][i];
            }
            if (column[0] != Symbol.EMPTY && isWinningLine(column)) {
                context.next(currentPlayer, true);
                return true;
            }
        }
        Symbol[] diagonal1 = new Symbol[Math.min(row, column)];
        Symbol[] diagonal2 = new Symbol[Math.min(row, column)];
        for (int i = 0; i < Math.min(row, column); i++) {
            diagonal1[i] = grid[i][i];
            diagonal2[i] = grid[i][column - 1 - i];
        }
        if (diagonal1[0] != Symbol.EMPTY && isWinningLine(diagonal1)) {
            context.next(currentPlayer, true);
            return true;
        }
        if (diagonal2[0] != Symbol.EMPTY && isWinningLine(diagonal2)) {
            context.next(currentPlayer, true);
            return true;
        }
        // Additional logic to handle a draw or continue in progress can be added
        // here
        for(int i=0; i<row;i++){
            for(int j=0;j<column;j++){
                if(grid[i][j] == Symbol.EMPTY) return false;
            }
        }
        return true;
    }
    private boolean isWinningLine(Symbol[] line) {
        Symbol first = line[0];
        for (Symbol s : line) {
            if (s != first) {
                return false;
            }
        }
        return true;
    }
}
