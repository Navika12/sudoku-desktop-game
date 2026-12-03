package models;

import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Test;

import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

public class SudokuRulesTest {

    @Test
    void testSameNumberTwiceInBoxIsInvalid() {
        SudokuBoard sudokuBoard = new SudokuBoard(new BacktrackingSudokuSolver());

        // Place 5 in two cells of the top-left box.
        // They are in different rows and different columns,
        // so only the box rule can detect the duplicate.
        sudokuBoard.getField(0, 0).setValue(5); // column 0, row 0
        sudokuBoard.getField(1, 1).setValue(5); // column 1, row 1

        assertFalse(sudokuBoard.isValidSudoku());
    }
}