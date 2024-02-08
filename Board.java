public class Board {
    public static int[][] createBoard(int rows, int colums){}

    public static int rowCount(int[][] board){}

    public static int columnCount(int[][] board){}

    public static boolean valid(int[][] board, int row, int column){}

    public static boolean canPlay(int[][] board, int column){}

    public static int play(int[][] board, int column, int piece){}

    public static int removeLastPlay(int[][] board, int column){}

    public static boolean full(int[][] board){}

    public static boolean winlnRow(int[][] board, int row, int piece, int length){}

    public static boolean winlnColumn(int[][] board, int column, int piece, int length){}

    public static boolean winInDiagonalBackslash(int[][] board, int piece, int length){}

    public static boolean winInDiagonalForwardslash(int[][] board, int piece, int length){}

    public static int[] hint(int[][] board, int piece, int length){}
}
