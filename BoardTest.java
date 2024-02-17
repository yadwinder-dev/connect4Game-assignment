import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
/**
 * CPSC 233 W24 Assignment 1 BoardTest Starter File
 * Holds a helper deep copy and example tests of deep copy
 * @author Jonathan Hudson
 * @email jwhudson@ucalgary.ca
 * @version 1.0
 */
public class BoardTest {

    /**
     * Used to make a copy of board before functions run, so that verify a function was non-destructive on board is easy
     * @param board The board to make deep copy of
     * @return A deep copy of given board
     */
    public int[][] deepCopy(int[][] board) {
        int[][] copy = new int[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            copy[i] = Arrays.copyOf(board[i], board[i].length);
        }
        return copy;
    }

    @Test
    public void deepCopyTestWithoutDeepEquals() {
        int[][] expected = new int[][]{{0, 1}};
        int[][] actual = deepCopy(expected);
        assertEquals(expected[0][0], actual[0][0]);
        assertEquals(expected[0][1], actual[0][1]);
    }


    @Test
    public void deepCopyTestNoChange() {
        int[][] expected = new int[][]{{0, 1}};
        int[][] actual = deepCopy(expected);
        assertTrue(Arrays.deepEquals(expected, actual));
    }

    @Test
    public void deepCopyTestChangeEntryIn2D() {
        int[][] expected = new int[][]{{0, 1}};
        int[][] actual = deepCopy(expected);
        actual[0][0] = 99;
        assertTrue(!Arrays.deepEquals(expected, actual));
    }

    @Test
    public void deepCopyTestSet1DRefToDiffButIdenticalArray() {
        int[][] expected = new int[][]{{0, 1}};
        int[][] actual = deepCopy(expected);
        actual[0] = new int[]{0,1};
        assertTrue(Arrays.deepEquals(expected, actual));
    }

    @Test
    public void deepCopyTestSet1DRefToDiffArray() {
        int[][] expected = new int[][]{{0, 1}};
        int[][] actual = deepCopy(expected);
        actual[0] = new int[]{0,99};
        assertTrue(!Arrays.deepEquals(expected, actual));
    }

    @Test
    public void random_board_creation(){
        int[][] expected = {
            {0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0},
        };

        assertArrayEquals(expected, Board.createBoard(7, 5));
    }

    @Test
    public void another_random_board_creation(){
        int[][] expected = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
        };

        assertArrayEquals(expected, Board.createBoard(6, 4));
    }

    @Test
    public void biggest_board_creation(){
        int[][] expected = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
        };

        assertArrayEquals(expected, Board.createBoard(8, 8));
    }

    @Test
    public void smallest_board_creation(){
        int[][] expected = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
        };

        assertArrayEquals(expected, Board.createBoard(4, 4));
    }

    @Test
    public void small_row_max_column(){
        int[][] expected = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
        };

        assertArrayEquals(expected, Board.createBoard(4, 8));
    }

    @Test
    public void max_row_small_column(){
        int[][] expected = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
        };

        assertArrayEquals(expected, Board.createBoard(8, 4));
    }

    

    @Test
    public void square_valid_test(){
        boolean actual = Board.valid(Board.createBoard(5, 5), 3, 2);
        boolean expected = true;

        assertEquals(expected, actual);
    }

    @Test
    public void outside_valid_test(){
        boolean actual = Board.valid(Board.createBoard(4, 5), 4, 2);
        boolean expected = false;

        assertEquals(expected, actual);
    }

    @Test
    public void negative_valid_test(){
        boolean actual = Board.valid(Board.createBoard(5, 5), -1, 2);
        boolean expected = true;

        assertEquals(!expected, actual);
    }

    /**Checks if set to check all values in a loop,
     * every time correct result is returned.
     */
    @Test
    public void quick_all_in_one_valid_test(){
        for(int row = 0; row < 100; row ++){
            for(int column = 0; column < 100; column ++){
                boolean expected = false;
                int[][] board_made = Board.createBoard(6, 5);
                boolean actual = Board.valid(board_made, row, column);
                if(row < Board.rowCount(board_made) && column < Board.columnCount(board_made)){
                    expected = true;
                }
                assertEquals(expected, actual);
            }
        }
    }

    /**This checks that even if the non zero values are not in last row,
     * still does work correctly and doesn't give "true" because last row in of 0s.
     */
    @Test
    public void base_zero_canplay_check(){
        int[][] board_made = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {1, 1, 1, 1, 1, 1, 1, 1},
            {0, 0, 0, 0, 0, 0, 0, 0},
        };
        boolean expected = true;
        for(int column = 0; column < Board.columnCount(board_made); column ++){
            boolean actual = Board.canPlay(board_made, column);
            assertEquals(expected, actual);
        }
    }

    /**Random pieces at random places. */
    @Test
    public void random_canplay_check(){
        int[][] board_made = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 1, 0, 0, 0},
            {0, 0, 1, 0, 2, 0, 0, 0},
            {0, 1, 1, 0, 2, 0, 1, 0},
        };
        boolean expected = true;
        for(int column = (Board.columnCount(board_made) - 1); column >= 0; column --){
            boolean actual = Board.canPlay(board_made, column);
            assertEquals(expected, actual);
        }
    }

    /**Half can be played and half not,
     * checks if every result is correctly returned.
     */
    @Test
    public void half_filled_canplay_check(){
        int[][] board_made = {
            {1, 0, 0, 1},
            {1, 1, 0, 1},
            {1, 1, 0, 1},
            {1, 1, 1, 1},
            {1, 1, 1, 1},
            {1, 1, 1, 1},
            {1, 1, 1, 1},
        };
        boolean expected = true;
        for(int column = (Board.columnCount(board_made) - 1); column >= 0; column --){
            boolean actual = Board.canPlay(board_made, column);
            if(column == 0 || column == 3){
                assertEquals(!expected, actual);
            }
            else{
                assertEquals(expected, actual);
            }
        }
    }

    /**Fully finished board. */
    @Test
    public void fully_finished_canplay_check(){
        int[][] board_made = {
            {1, 2, 1, 2, 1, 1, 1, 1},
            {1, 1, 1, 1, 2, 2, 1, 1},
            {1, 2, 1, 2, 1, 1, 1, 1},
            {1, 1, 1, 1, 2, 2, 1, 1},
            {1, 1, 1, 1, 1, 1, 1, 1},
            {1, 1, 1, 1, 1, 1, 1, 1},
            {1, 2, 1, 2, 1, 1, 1, 1},
            {1, 1, 1, 1, 2, 2, 1, 1},
        };
        boolean expected = true;
        for(int column = (Board.columnCount(board_made) - 1); column >= 0; column --){
            boolean actual = Board.canPlay(board_made, column);
            assertEquals(!expected, actual);
        }
    }
    
    @Test
    public void play_in_said_column(){

    }

    @Test
    public void obvious_case_winInRow(){
        int[][] board_made = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 1, 0, 0, 0},
            {0, 0, 1, 1, 1, 0, 0, 0},
        };
        boolean expected = true;
        boolean actual = Board.winInRow(board_made, 7, 1, 3);

        assertEquals(expected, actual);
    }

    @Test
    public void obvious_case_winInColumn(){
        int[][] board_made = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 1, 0, 0, 0},
            {0, 0, 0, 0, 1, 0, 0, 0},
            {0, 0, 0, 0, 1, 1, 0, 0},
        };
        boolean expected = true;
        boolean actual = Board.winInColumn(board_made, 4, 1, 3);

        assertEquals(expected, actual);
    }

    @Test
    public void obvious_case_winInDiagonalBackslash(){
        int[][] board_made = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 0, 0, 1, 0, 1, 0},
            {0, 0, 0, 0, 0, 1, 0, 0},
        };
        boolean expected = true;
        boolean actual = Board.winInDiagonalBackslash(board_made, 1, 3);

        assertEquals(expected, actual);
    }

    @Test
    public void obvious_case_winInDiagonalFrontSlash(){
        int[][] board_made = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 1, 0},
            {0, 0, 0, 0, 0, 1, 0, 1},
            {0, 0, 0, 0, 1, 0, 1, 0},
            {0, 0, 0, 1, 0, 0, 0, 0},
        };
        boolean expected = true;
        boolean actual = Board.winInDiagonalForwardSlash(board_made, 1, 4);

        assertEquals(expected, actual);
    }

    @Test
    public void right_frontslash_case_hint(){
        int[][] board_made = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 1, 0, 0, 0},
            {0, 0, 0, 1, 0, 0, 0, 0},
            {0, 1, 1, 0, 0, 0, 0, 0},
        };
        int[] expected = {6, 1};
        int[] actual = Board.hint(board_made, 1, 3);

        assertArrayEquals(expected, actual);
    }

    @Test
    public void right_backslash_case_hint(){
        int[][] board_made = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {1, 0, 0, 0, 0, 0, 0, 0},
            {2, 1, 0, 0, 0, 0, 0, 0},
            {1, 2, 1, 2, 0, 0, 0, 0},
        };
        int[] expected = {6, 3};
        int[] actual = Board.hint(board_made, 1, 3);

        assertArrayEquals(expected, actual);
    }

    @Test
    public void right_row_case_hint(){
        int[][] board_made = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 1, 0, 0, 0},
            {0, 0, 0, 1, 0, 0, 0, 0},
            {1, 1, 1, 2, 0, 0, 0, 0},
        };
        int[] expected = {6, 0};
        int[] actual = Board.hint(board_made, 1, 3);

        assertArrayEquals(expected, actual);
    }

    @Test
    public void right_column_case_hint(){
        int[][] board_made = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0},
            {0, 2, 1, 0, 0, 0, 0, 0},
        };
        int[] expected = {7, 3};
        int[] actual = Board.hint(board_made, 1, 3);

        assertArrayEquals(expected, actual);
    }

    @Test
    public void incomplete_len_backslash_case_hint(){
        int[][] board_made = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {2, 1, 0, 1, 0, 0, 0, 0},
            {2, 2, 1, 2, 0, 0, 0, 0},
        };
        int[] expected = {5, 0};
        int[] actual = Board.hint(board_made, 1, 3);

        assertArrayEquals(expected, actual);
    }

    @Test
    public void incomplete_len_frontslash_case_hint(){
        int[][] board_made = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 1, 0, 0, 0},
            {0, 1, 0, 1, 2, 0, 0, 0},
            {0, 2, 0, 2, 2, 0, 0, 0},
        };
        int[] expected = {7, 2};
        int[] actual = Board.hint(board_made, 1, 3);

        assertArrayEquals(expected, actual);
    }

    @Test
    public void incomplete_len_row_case_hint(){
        int[][] board_made = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 1, 0, 0, 0},
            {0, 0, 1, 1, 0, 0, 0, 0},
            {0, 1, 1, 2, 0, 0, 0, 0},
        };
        int[] expected = {7, 0};
        int[] actual = Board.hint(board_made, 1, 3);

        assertArrayEquals(expected, actual);
    }

    @Test
    public void incomplete_len_column_case_hint(){
        int[][] board_made = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0},
            {0, 1, 1, 0, 0, 0, 0, 0},
        };
        int[] expected = {7, 0};
        int[] actual = Board.hint(board_made, 1, 3);

        assertArrayEquals(expected, actual);
    }

    @Test
    public void finding_hint_randomized_board(){
        int[][] board_made = {
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 1, 2, 1, 2, 0, 0, 0},
            {2, 2, 2, 1, 1, 0, 0, 0},
            {2, 1, 1, 2, 1, 0, 0, 0},
            {2, 1, 1, 2, 1, 1, 1, 2},
        };
        int[] expected = {3, 3};
        int[] actual = Board.hint(board_made, 2, 4);

        assertArrayEquals(expected, actual);
    }
    
    @Test
    public void no_hint_test(){
        int[][] board_made = Board.createBoard(8, 8);
        int[] expected = {-1, -1};
        int[] actual = Board.hint(board_made, 2, 3);

        assertArrayEquals(expected, actual);
    }
}

