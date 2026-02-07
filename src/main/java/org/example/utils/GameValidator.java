package org.example.utils;

import org.example.dtos.GameTurnRequestDto;
import org.example.dtos.NewGameRequestDto;
import org.example.entities.Game;
import org.example.exceptions.CellAlreadyCheckedException;
import org.example.exceptions.GameCompletedException;
import org.example.exceptions.IncorrectCellException;
import org.example.exceptions.MinesMoreThanCellsException;

public class GameValidator {
    public static void validateMinesCount(NewGameRequestDto newGameRequestDto) {
        if (newGameRequestDto.getWidth() * newGameRequestDto.getHeight() - 1 < newGameRequestDto.getMinesCount()){
            throw new MinesMoreThanCellsException();
        }
    }

    public static void validateTurnData(Game game, GameTurnRequestDto gameTurnRequestDto) {
        if (game.getWidth() < gameTurnRequestDto.getRow() || game.getHeight() < gameTurnRequestDto.getCol()){
            throw new IncorrectCellException();
        }
        if (game.getCompleted()){
            throw new GameCompletedException();
        }
        if (!game.getMaskField()[gameTurnRequestDto.getRow()][gameTurnRequestDto.getCol()].equals(" ")){
            throw new CellAlreadyCheckedException();
        }
    }
}
