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
        boolean existence = false;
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

    public static int play(int[][] board, int column, int piece){
        int row = rowCount(board);

        int judgement = -1;
        while(row >= -1){
            row --;
            if(board[row][column] == 0){
                board[row][column] = piece;
                judgement = row;;
            }
        }
        
        return judgement;

        
    }

    public static int removeLastPlay(int[][] board, int column){
        int judgement = -1;
        int row = 0;

        while(row < rowCount(board)){
            if(board[row][column] != 0){
                board[row][column] = 0;
                judgement = row;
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

        for
    }

    public static boolean winlnColumn(int[][] board, int column, int piece, int length){}

    public static boolean winInDiagonalBackslash(int[][] board, int piece, int length){}

    public static boolean winInDiagonalForwardslash(int[][] board, int piece, int length){}

    public static int[] hint(int[][] board, int piece, int length){}
}
