package org.example.utils;

import org.example.entities.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;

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

        Game actual = minesweeperGameUtils.openCell(0, 3, game);

        assertThat(actual)
                .usingRecursiveComparison()
                .ignoringFields("id")
                .isEqualTo(gameAfterTurn);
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

        Game actual = minesweeperGameUtils.openCell(0, 1, game);

        assertThat(actual)
                .usingRecursiveComparison()
                .ignoringFields("id")
                .isEqualTo(gameAfterTurn);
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

        Game actual = minesweeperGameUtils.openCell(0, 0, game);

        assertThat(actual)
                .usingRecursiveComparison()
                .ignoringFields("id")
                .isEqualTo(gameAfterTurn);
    }
}
