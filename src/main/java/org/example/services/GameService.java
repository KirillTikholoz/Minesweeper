package org.example.services;

import lombok.RequiredArgsConstructor;
import org.example.dtos.GameTurnRequestDto;
import org.example.dtos.NewGameRequestDto;
import org.example.entities.Game;
import org.example.exceptions.*;
import org.example.repositories.GameRepository;
import org.example.utils.MinesweeperGameUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GameService {
    private final MinesweeperGameUtils minesweeperGameUtils;
    private final GameRepository gameRepository;

    private void validateMinesCount(NewGameRequestDto newGameRequestDto) {
        if (newGameRequestDto.getWidth() * newGameRequestDto.getHeight() - 1 < newGameRequestDto.getMinesCount()){
            throw new MinesMoreThanCellsException();
        }
    }

    private void validateTurnData(Game game, GameTurnRequestDto gameTurnRequestDto) {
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
    private Game createGameEntity(NewGameRequestDto newGameRequestDto){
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
    private void initGameFields(NewGameRequestDto newGameRequestDto, Game game){
        String[][] newMainField = minesweeperGameUtils.initField(
                newGameRequestDto.getWidth(),
                newGameRequestDto.getHeight(),
                newGameRequestDto.getMinesCount()
        );
        String[][] newMaskField = minesweeperGameUtils.createMask(
                newGameRequestDto.getWidth(),
                newGameRequestDto.getHeight()
        );
        game.setMainField(newMainField);
        game.setMaskField(newMaskField);
    }

    @Transactional
    public Game createGame(NewGameRequestDto newGameRequestDto) {
        validateMinesCount(newGameRequestDto);
        Game game = createGameEntity(newGameRequestDto);
        initGameFields(newGameRequestDto, game);
        return gameRepository.save(game);
    }

    @Transactional
    public Game makeTurn(GameTurnRequestDto gameTurnRequestDto){
        Game game = gameRepository.findById(gameTurnRequestDto.getGameId()).orElseThrow(
                () -> new GameNotFoundException("Game not found")
        );
        validateTurnData(game, gameTurnRequestDto);
        Game newGame = minesweeperGameUtils.openCell(gameTurnRequestDto.getRow(), gameTurnRequestDto.getCol(), game);
        gameRepository.save(newGame);
        return game;
    }
}
