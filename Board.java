/**
 * CPSC 233 W24 Assignment 1
 * Name: Yadwinder Singh Dhaliwal
 * Email: yadwinder.dhaliwal@ucalgary.ca
 * UCID: 30231610
 */
public class Board {

    /**
     * No piece in board (empty)
     */
    public static final int EMP = Game.EMP;
    /**
     * Connect-L Red Piece
     */
    public static final int RED = Game.RED;
    /**
     * Connect-L Blue Piece
     */
    public static final int BLU = Game.BLU;

    //Students should enter their functions below here

    //Creates emplty board with 0s.
    public static int[][] createBoard(int rows, int columns){
        int[][] board = new int[rows][columns];
        for(int x = 0; x < rows; x ++){
            for(int y = 0; y < columns; y ++){
                board[x][y] = 0;
            }
        }

        return board;
    }

    //".length" counts number of arrays inside the 2D array.
    public static int rowCount(int[][] board){
        int num_rows = board.length;
        return num_rows;
    }

    //"[0].length" counts number of values inside the each arrays in the 2D array.
    public static int columnCount(int[][] board){
        int num_column = board[0].length;
        return num_column;
    }

    //By inputing row and column, verifies if these exist in the 2D array.
    public static boolean valid(int[][] board, int row, int column){
        int rows = rowCount(board);
        int columns = columnCount(board);
        boolean validity;
        //If the value of row and column exists in the range, then it passes the check.
        if(row >= 0 && column >= 0 && row < rows && column < columns){
            validity = true;
        }
        else{
            validity = false;
        }
        return validity;
    }

    //Check if there is any "empty" space on the board in any column.
    public static boolean canPlay(int[][] board, int column){
        boolean existence = false;
        //"!existence", if any exist, loop stops and a correct result is returned.
        for(int row = (rowCount(board) - 1); row >= 0 && !existence; row --){
            if(board[row][column] == 0){
                existence = true;
            }
        }
        return existence;
    }

    //If any empty space in any column, it will replace the empty space with "piece" on the most bottom empty value.
    public static int play(int[][] board, int column, int piece){
        int judgement = -1;

        for(int row = (rowCount(board) - 1); row >= 0 && judgement == -1; row --){
            if(board[row][column] == 0){
                //Assigns the particular value as piece.
                board[row][column] = piece;
                judgement = row;
            }
        }
        return judgement;
    }

    //Used in hint() when checking for any winning situation.
    public static int removeLastPlay(int[][] board, int column){
        int judgement = -1;
        boolean stoploop = false;

        for(int row = 0; row < rowCount(board) && !stoploop; row ++){
            if(board[row][column] != 0){
                //Replaces the "piece" with empty space.
                board[row][column] = 0;
                judgement = row;
                //If the code satisfies the condition, this "stoploop" helps to stop the loop.
                stoploop = true;
            }
        }
        return judgement;
    }

    //Iterates in whole array and if there is no empty or 0 in it, then returns true.
    public static boolean full(int[][] board){
        boolean judgement = true;
        for(int row = 0; row < rowCount(board); row ++){
            for(int column = 0; column < columnCount(board); column ++){
                if(board[row][column] == 0){
                    judgement = false;
                }
            }
        }
        return judgement;
    }

    //Any consequetive pieces and any perpendicular on first and last of the consequtive piece satisfies this.
    public static boolean winInRow(int[][] board, int row, int piece, int length){
        boolean judgement = false;

        for(int column = 0; column <= (columnCount(board) - length); column ++){
            boolean stoploop = false;
            int count = 0;
            boolean L = false;
            for(int check = 0; check < length && !stoploop; check ++){
                if(board[row][column + check] != piece){
                    stoploop = true;
                }
                if(board[row][column + check] == piece){
                    //Counts length/
                    count ++;

                    //To check if "L" is formed.
                    if(count == 1 || count == length){
                        if(row > 0 && board[row - 1][column + check] == piece){
                            L = true;
                        }
                        else if(row < (rowCount(board) - 1) && board[row + 1][column + check] == piece){
                            L = true;
                        }
                    }
                }
            }
            if(count == length && L == true){
                judgement = true;
            }
        }
        return judgement;
    }

        //Any consequetive pieces and any perpendicular on first and last of the consequtive piece satisfies this.
    public static boolean winInColumn(int[][] board, int column, int piece, int length){
        boolean judgement = false;

        for(int row = 0; row <= (rowCount(board) - length); row ++){
            boolean stoploop = false;
            int count = 0;
            boolean L = false;
            for(int check = 0; check < length && !stoploop; check ++){
                if(board[row + check][column] != piece){
                    stoploop = true;
                }

                //To check if "L" is formed.
                if(board[row + check][column] == piece){
                    //Counts length/
                    count ++;
                    if(count == 1 || count == length){
                        if(column > 0 && board[row + check][column - 1] == piece){
                            L = true;
                        }
                        else if(column < (columnCount(board) - 1) && board[row + check][column + 1] == piece){
                            L = true;
                        }
                    }
                }
            }
            if(count == length && L == true){
                judgement = true;
            }
        }
        return judgement;
    }

        //Any consequetive pieces and any perpendicular on first and last of the consequtive piece satisfies this.
    public static boolean winInDiagonalBackslash(int[][] board, int piece, int length){
        boolean judgement = false;

        for(int row = 0; row <= (rowCount(board) - length) && !judgement; row ++){
            for(int column = 0; column <= (columnCount(board) - length) && !judgement; column ++){
                boolean stoploop = false;
                int count = 0;
                boolean L = false;
                for(int check = 0; check < length && !stoploop; check ++){
                    if(board[row + check][column + check] != piece){
                        stoploop = true;
                    }
                    else if(board[row + check][column + check] == piece){
                        //Counts length/
                        count ++;

                        //To check if "L" is formed.
                        if(count == 1 || count == length){
                            if((row + check) > 0 && (column + check) < (columnCount(board) - 1)){
                                if(board[row + check - 1][column + check + 1]== piece){
                                    L = true;
                                }
                            }
                            else if((row + check) < (rowCount(board) - 1) && (column + check) > 0){
                                if (board[row + check + 1][column + check - 1] == piece){
                                    L = true;
                                }
                                L = true;
                            }
                        }
                    }
                    if(count == 3 && L == true){
                        judgement = true;
                    }
                }
            }
        }
        return judgement;
    }

        //Any consequetive pieces and any perpendicular on first and last of the consequtive piece satisfies this.
    public static boolean winInDiagonalForwardSlash(int[][] board, int piece, int length){
        boolean judgement = false;

        for(int row = 0; row <= (rowCount(board) - length); row ++){
            for(int column = (columnCount(board) - 1); column >= (length - 1); column --){
                boolean stoploop = false;
                int count = 0;
                boolean L = false;
                for(int check = 0; check < length && !stoploop; check ++){
                    if(board[row + check][column - check] != piece){
                        stoploop = true;
                    }
                    if(board[row + check][column - check] == piece){
                        //Counts length/
                        count ++;
                        //To check if "L" is formed.
                        if(count == 1 || count == length){
                            if((row + check) > 0 && (column - check) > 0){
                                if(board[row + check - 1][column - check - 1]== piece){
                                    L = true;
                                }
                            }
                            if((row + check) < (rowCount(board) - 1) && (column - check) < (columnCount(board) - 1)){
                                if (board[row + check + 1][column - check + 1] == piece){
                                    L = true;
                                }
                            }
                        }
                    }
                    if(count == 3 && L == true){
                        judgement = true;
                    }
                }
        
            }
        }
        return judgement;
    }

    //ries to find any {row, column} to win the game.
    public static int[] hint(int[][] board, int piece, int length){
        int[] location = new int[2];
        //Default assigned values if no hint found.
        location[0] = -1;
        location[1] = -1;
        boolean stoploop = false;

        for(int column = 0; column < columnCount(board) && !stoploop; column ++){
            if(canPlay(board, column)){
                play(board, column, piece);
                if(won(board, piece, length)){
                    location[0] = Board.removeLastPlay(board, column);
                    location[1] = column;
                    board[location[0]][column] = 0;
                    //Stop loop if hint found.
                    stoploop = true;
                    //removes the played position that was used to verify the winning hint situation.
                    removeLastPlay(board, column);
                    return location;
                }
                else{
                    //removes the played position that was used to verify the winning hint situation.
                    removeLastPlay(board, column);
                }
            }
        }
        return location;
    }

    private static boolean winInAnyRow(int[][] board, int piece, int length) {
        for (int row = 0; row < board.length; row++) {
            if (winInRow(board, row, piece, length)) {
                return true;
            }
        }
        return false;
    }

    //Students should enter their functions above here
    /**
     * Is there a win in given board in any row of board
     *
     * @param board The 2D array board of size rows (dimension 1) and columns (dimension 2)
     * @param piece The piece to look for length in a row for any row
     * @return True if there is length in any row, False otherwise
     */

    /**
     * Is there a win in given board in any column of board
     *
     * @param board The 2D array board of size rows (dimension 1) and columns (dimension 2)
     * @param piece The piece to look for length in a row for any column
     * @return True if there is length in any column, False otherwise
     */
    private static boolean winInAnyColumn(int[][] board, int piece, int length) {
        for (int col = 0; col < board[0].length; col++) {
            if (winInColumn(board, col, piece, length)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Is there a win in given board in any diagonal of board
     *
     * @param board The 2D array board of size rows (dimension 1) and columns (dimension 2)
     * @param piece The piece to look for length in a row for any diagonal
     * @return True if there is length in any diagonal /\, False otherwise
     */
    private static boolean winInAnyDiagonal(int[][] board, int piece, int length) {
        return winInDiagonalBackslash(board, piece, length) || winInDiagonalForwardSlash(board, piece, length);
    }

    /**
     * Has the given piece won the board
     *
     * @param board The 2D array board of size rows (dimension 1) and columns (dimension 2)
     * @param piece The piece to check for a win
     * @return True if piece has won
     */
    public static boolean won(int[][] board, int piece, int length) {
        return winInAnyRow(board, piece, length) || winInAnyColumn(board, piece, length) || winInAnyDiagonal(board, piece, length);
    }

    /**
     * This function determines if the game is complete due to a win or tie by either player
     *
     * @param board The 2D array board of size rows (dimension 1) and columns (dimension 2)
     * @return True if game is complete, False otherwise
     */
    public static boolean isGameOver(int[][] board, int length) {
        return full(board) || won(board, RED, length) || won(board, BLU, length);
    }
}
