package org.example.utils;

import lombok.RequiredArgsConstructor;
import org.example.dtos.NewGameRequestDto;
import org.example.entities.Game;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
@RequiredArgsConstructor
public class MinesweeperGameUtils {

    public Game createGameEntity(NewGameRequestDto newGameRequestDto){
        Game game = new Game();
        game.setWidth(newGameRequestDto.getWidth());
        game.setHeight(newGameRequestDto.getHeight());
        game.setMinesCount(newGameRequestDto.getMinesCount());
        game.setCompleted(false);
        game.setCountFreeCells(
                newGameRequestDto.getWidth() * newGameRequestDto.getHeight() - newGameRequestDto.getMinesCount()
        );
        return game;
    }
    public void initGameFields(NewGameRequestDto newGameRequestDto, Game game){
        String[][] newMainField = initField(
                newGameRequestDto.getWidth(),
                newGameRequestDto.getHeight(),
                newGameRequestDto.getMinesCount()
        );
        String[][] newMaskField = createMask(
                newGameRequestDto.getWidth(),
                newGameRequestDto.getHeight()
        );
        game.setMainField(newMainField);
        game.setMaskField(newMaskField);
    }

    private void initWithZeros(int rows, int cols, String[][] field){
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                field[i][j] = "0";
            }
        }
    }
    private void placementMines(int rows, int cols, int mines, String[][] field){
        Random random = new Random();
        int placedMines = 0;

        while (placedMines < mines) {
            int row = random.nextInt(rows);
            int col = random.nextInt(cols);
            if (!field[row][col].equals("M")) {
                field[row][col] = "M";
                placedMines++;
            }
        }
    }

    private int countAdjacentMines(String[][] field, int row, int col) {
        int allRows = field.length;
        int allCols = field[0].length;
        int count = 0;
        for (int i = row - 1; i <= row + 1; i++) {
            for (int j = col - 1; j <= col + 1; j++) {
                if (i >= 0 && i < allRows && j >= 0 && j < allCols && !(i == row && j == col) && field[i][j].equals("M")) {
                    count++;
                }
            }
        }
        return count;
    }

    private void calcCountMinesAroundCells(int rows, int cols, String[][] field){
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (!field[i][j].equals("M")) {
                    int mineCount = countAdjacentMines(field, i, j);
                    field[i][j] = String.valueOf(mineCount);
                }
            }
        }
    }

    private void openMine(int allRows, int allCols, String[][] mainField, String[][] maskField, Game game){
        for (int i = 0; i < allRows; i++) {
            for (int j = 0; j < allCols; j++) {
                if (maskField[i][j].equals(" ")) {
                    if (mainField[i][j].equals("M")) {
                        maskField[i][j] = "X";
                    } else {
                        maskField[i][j] = mainField[i][j];
                    }
                }
            }
        }
        game.setCompleted(true);
    }

    private void openZeroBlock(int row, int col,
                               int allRows, int allCols,
                               String[][] mainField, String[][] maskField,
                               Game game
    ){
        for (int i = row - 1; i <= row + 1; i++) {
            for (int j = col - 1; j <= col + 1; j++) {
                if (i >= 0 && i < allRows && j >= 0 && j < allCols && !(i == row && j == col) && maskField[i][j].equals(" ")) {
                    openNumber(i, j, allRows, allCols, mainField, maskField, game);
                }
            }
        }
    }

    private void openNumber(int row, int col,
                            int allRows, int allCols,
                            String[][] mainField, String[][] maskField,
                            Game game
    ){
        maskField[row][col] = mainField[row][col];
        game.setCountFreeCells(game.getCountFreeCells() - 1);

        if (game.getCountFreeCells() == 0){
            game.setMaskField(CopyUtils.deepCopyStringArray(game.getMainField()));
            game.setCompleted(true);
        }

        if (mainField[row][col].equals("0")) {
            openZeroBlock(row, col, allRows, allCols, mainField, maskField, game);
        }
    }

    private String[][] initField(int rows, int cols, int mines){
        String[][] field = new String[rows][cols];

        initWithZeros(rows, cols, field);
        placementMines(rows, cols, mines, field);
        calcCountMinesAroundCells(rows, cols, field);

        return field;
    }

    private String[][] createMask(int rows, int cols){
        String[][] mask = new String[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                mask[i][j] = " ";
            }
        }
        return mask;
    }

    public Game openCell(int row, int col, Game game){
        Game newGame = CopyUtils.copyGame(game);
        String[][] mainField = newGame.getMainField();
        String[][] maskField = newGame.getMaskField();
        int allRows = newGame.getWidth();
        int allCols = newGame.getHeight();

        if (mainField[row][col].equals("M")){
            openMine(allRows, allCols, mainField, maskField, newGame);
        } else if (maskField[row][col].equals(" ")) {
            openNumber(row, col, allRows, allCols, mainField, maskField, newGame);
        }
        return newGame;
    }
}
