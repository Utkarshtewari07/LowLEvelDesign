
<h1>KEY REQUIREMENTS</h1>

<body>
1. Support two-player, real-time, turn-based chess gameplay online.
2. Enforce the official international chess rules throughout gameplay.
3. Randomly assign player colors (white or black) at the start of the game.
4. Initialize the game board with 16 pieces per player in standard positions.
5. The player with the white pieces always makes the first move.
6. Players are not allowed to undo or retract their moves.
7. Maintain a complete move history for every game session.
8. Recognize all valid game-ending scenarios: checkmate, stalemate, draw, resignation, and forfeiture.
9. Implement all special moves: castling, en passant, and pawn promotion.
</body> 

*******
<h1> Actors </h1>
    <comment> This section outlines the main actor who interacts with the chess game system.</comment>

1. Player
   1. Participates in a chess match by starting games, making moves, reviewing game state, and ending games via resignation or forfeiture.


** Important Clases**

1. Cell -> Represent each box on the chess board i.e. it will have row, column and piece it holds
2. ChessBoard -> Contains boxes and it is associated with chess game
3. Piece -> 
4. Move -> Captures details of players move from x to y cell
5. Player -> Represents a user participating in the game.
6. ChessMoveController -> Validates and executes moves based on chess rules.
7. ChessGameView -> Displays the board and game status to players.
8. ChessGame -> Coordinates gameplay, turn-taking, game state, and results.
9. GameStatus -> Indicates the current status: in progress, draw, white wins, black wins, etc.
10. MoveType -> Classifies move types: regular, castling, en passant, promotion.

