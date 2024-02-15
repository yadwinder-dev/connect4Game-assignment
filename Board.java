/**
 * CPSC 233 W24 Assignment 1 Starter to use to make Board.java
 * @author Jonathan Hudson
 * @email jwhudson@ucalgary.ca
 * @version 1.0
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


    //Students should enter their functions above here
    /**
     * Is there a win in given board in any row of board
     *
     * @param board The 2D array board of size rows (dimension 1) and columns (dimension 2)
     * @param piece The piece to look for length in a row for any row
     * @return True if there is length in any row, False otherwise
     */
    private static boolean winInAnyRow(int[][] board, int piece, int length) {
        for (int row = 0; row < board.length; row++) {
            if (winInRow(board, row, piece, length)) {
                return true;
            }
        }
        return false;
    }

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

    public static int[][] createBoard(int rows, int columns){
        int[][] board = new int[rows][columns];
        for(int x = 0; x < rows; x ++){
            for(int y = 0; y < columns; y ++){
                board[x][y] = 0;
            }
        }

        return board;
    }

    public static int rowCount(int[][] board){
        int num_rows = board.length;
        return num_rows;
    }

    public static int columnCount(int[][] board){
        int num_column = board[0].length;
        return num_column;
    }

    public static boolean valid(int[][] board, int row, int column){
        int rows = rowCount(board);
        int columns = columnCount(board);
        boolean validity;
        if(row >= 0 && column >= 0 && row < rows && column < columns){
            validity = true;
        }
        else{
            validity = false;
        }
        return validity;
    }

    public static boolean canPlay(int[][] board, int column){
        boolean existence = false;
        for(int row = 0; row < rowCount(board); row ++){
            if(board[row][column] == 0){
                existence = true;
                row = rowCount(board);
            }
            else{
                existence = false;
            }
        }
        return existence;
    }

    public static int play(int[][] board, int column, int piece){
        int row = rowCount(board) - 1;

        int judgement = -1;
        while(row > -1){
            if(board[row][column] == 0){
                board[row][column] = piece;
                judgement = row;;
            }
            row --;
        }
        return judgement;   
    }

    public static int removeLastPlay(int[][] board, int column){
        int judgement = -1;

        for(int row = 0; row < rowCount(board); row ++){
            if(board[row][column] != 0){
                board[row][column] = 0;
                judgement = row;

                row = rowCount(board);
            }
            row ++;
        }
        return judgement;
    }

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

    public static boolean winlnRow(int[][] board, int row, int piece, int length){
        boolean judgement = false;

        for(int column = 0; column <= (columnCount(board) - length); column ++){
            int count = 0;
            boolean L = false;
            for(int check = 0; check < length; check ++){
                if(board[row][column + check] == piece){
                    count ++;
                    if(count == 1 || count == length){
                        if(row != 0 && board[row - 1][column + check] == piece){
                            L = true;
                        }
                        else if(row != (rowCount(board) - 1) && board[row + 1][column + check] == piece){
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

    public static boolean winlnColumn(int[][] board, int column, int piece, int length){
        boolean judgement = false;

        for(int row = 0; row <= (rowCount(board) - length); row ++){
            int count = 0;
            boolean L = false;
            for(int check = 0; check < length; check ++){
                if(board[row + check][column] == piece){
                    count ++;
                    if(count == 1 || count == length){
                        if(column != 0 && board[row + check][column - 1] == piece){
                            L = true;
                        }
                        else if(column != (columnCount(board) - 1) && board[row + check][column + 1] == piece){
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

    public static boolean winlnDiagonalBackslash(int[][] board, int piece, int length){
        boolean judgement = false;

        for(int row = 0; row <= (rowCount(board) - length); row ++){
            for(int column = 0; column <= (columnCount(board) - length); column ++){
                int count = 0;
                boolean L = false;
                for(int check = 0; check < length; check ++){
                    if(board[row + check][column + check] == piece){
                        count ++;
                        if(count == 1 || count == length){
                            if((row != 0 || column != (columnCount(board) - 1)) && board[row + check - 1][column + check + 1] == piece){
                                L = true;
                            }
                            else if((row != (rowCount(board) - 1) || column != 0) && board[row + check + 1][column + check - 1] == piece){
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
        return judgement;
    }

    public static boolean winlnDiagonalForwardslash(int[][] board, int piece, int length){
        boolean judgement = false;

        for(int row = 0; row <= (rowCount(board) - length); row ++){
            for(int column = 0; column <= (columnCount(board) - length); column ++){
                int count = 0;
                boolean L = false;
                for(int check = 0; check < length; check ++){
                    if(board[row + check][column - check] == piece){
                        count ++;
                        if(count == 1 || count == length){
                            if((row != 0 || column != 0) && board[row + check - 1][column + check - 1] == piece){
                                L = true;
                            }
                            else if((row != (rowCount(board) - 1) || column != (columnCount(board) - 1)) && board[row + check + 1][column + check + 1] == piece){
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
        return judgement;
    }

    public static int[] hint(int[][] board, int piece, int length){
        int hint_row = -1;
        int hint_column = -1;
        for(int column = 0; column < columnCount(board); column ++){
            if(canPlay(board, column) == true){
                if(play(board, column, piece) != -1){
                    int row = Board.play(board, column, piece);
                    board[row][column] = piece;
                    if(winlnColumn(board, column, piece, length) == true || winlnDiagonalBackslash(board, piece, length) == true || winlnDiagonalForwardslash(board, piece, length) == true || winlnRow(board, row, piece, length) == true){
                        hint_row = Board.removeLastPlay(board, column);
                        hint_column = column;
                        board[hint_row][column] = 0;

                        column = columnCount(board);
                    }
                    else{
                        Board.removeLastPlay(board, column);
                    }
                }
            }
        }
        int[] location = {hint_row, hint_column};
        return location;
    }
}
