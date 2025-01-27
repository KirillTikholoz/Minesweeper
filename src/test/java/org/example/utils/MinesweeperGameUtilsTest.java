package org.example.utils;

import org.example.entities.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class MinesweeperGameUtilsTest {
    @InjectMocks
    private MinesweeperGameUtils minesweeperGameUtils;

    private String[][] mainField;
    private String[][] maskField;
    private Game game;

    @BeforeEach
    void setUp() {
        mainField = new String[][] {
                {"M", "2", "0", "0"},
                {"M", "2", "0", "0"},
                {"3", "3", "1", "0"},
                {"M", "M", "1", "0"},
        };
        maskField = new String[][] {
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
                {" ", " ", " ", " "}
        };
        game = new Game(
                1L,
                4,
                4,
                4,
                false,
                12,
                mainField,
                maskField
        );
    }

    @Test
    public void successfulMakeTurnWithZeroCell(){
        String[][] maskFieldAfterTurn = {
                {" ", "2", "0", "0"},
                {" ", "2", "0", "0"},
                {" ", "3", "1", "0"},
                {" ", " ", "1", "0"},
        };
        Game gameAfterTurn = new Game(
                1L,
                4,
                4,
                4,
                false,
                1,
                mainField,
                maskFieldAfterTurn
        );

        assertEquals(gameAfterTurn, minesweeperGameUtils.openCell(0, 3, game));
    }

    @Test
    public void successfulMakeTurnWithNumberButNotZeroCell(){
        String[][] maskFieldAfterTurn = {
                {" ", "2", " ", " "},
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
        };
        Game gameAfterTurn = new Game(
                1L,
                4,
                4,
                4,
                false,
                11,
                mainField,
                maskFieldAfterTurn
        );

        assertEquals(gameAfterTurn, minesweeperGameUtils.openCell(0, 1, game));
    }

    @Test
    public void successfulMakeTurnWithMine(){
        String[][] maskFieldAfterTurn = {
                {"X", "2", "0", "0"},
                {"X", "2", "0", "0"},
                {"3", "3", "1", "0"},
                {"X", "X", "1", "0"},
        };
        Game gameAfterTurn = new Game(
                1L,
                4,
                4,
                4,
                true,
                12,
                mainField,
                maskFieldAfterTurn
        );

        assertEquals(gameAfterTurn, minesweeperGameUtils.openCell(0, 0, game));
    }

    @Test
    public void successfulCreateMask(){
        int rows = 4;
        int cols = 4;

        String[][] mask = minesweeperGameUtils.createMask(rows, cols);
        for (int i = 0; i < rows; i++){
            for (int j = 0; j < cols; j++){
                assertEquals(" ", mask[i][j]);
            }
        }
    }
}
