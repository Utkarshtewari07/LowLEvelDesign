package TicTacToeGame;

import java.util.Scanner;

public class HumanStrategy implements PlayerStrategy{
    private Scanner sc;
    private String playerName ;

    HumanStrategy(String playerName){
        this.sc = new Scanner(System.in);
        this.playerName = playerName;
    }


    public Position makeMove(Board board){
        System.out.println("Implementing Human Strategy");
        while(true){
            try{
                System.out.println("Enter your move row[0-2] and column [0-2] "+ playerName);
                int row = sc.nextInt();
                int column = sc.nextInt();

                // Check if it is a valid move
                if(board.checkIsValidMove(row, column)){
                    return new Position(row, column);
                    // Make the move on the board and update the context such that next player needs to move
                }
                System.out.println("Invalid move. Try again.");
            }
            catch (Exception e){
                System.out.println("Enter a valid char");
            }

        }
    }
}
