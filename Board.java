public class Board {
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
        int rows = rowCount(board);
        boolean existence;
        for(int row = 0; row < rows; row ++){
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

    public static int play(int[][] board, int column, int piece){}

    public static int removeLastPlay(int[][] board, int column){}

    public static boolean full(int[][] board){}

    public static boolean winlnRow(int[][] board, int row, int piece, int length){}

    public static boolean winlnColumn(int[][] board, int column, int piece, int length){}

    public static boolean winInDiagonalBackslash(int[][] board, int piece, int length){}

    public static boolean winInDiagonalForwardslash(int[][] board, int piece, int length){}

    public static int[] hint(int[][] board, int piece, int length){}
}
