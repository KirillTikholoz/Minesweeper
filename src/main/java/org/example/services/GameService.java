package org.example.services;

import lombok.RequiredArgsConstructor;
import org.example.dtos.GameTurnRequestDto;
import org.example.dtos.NewGameRequestDto;
import org.example.entities.Game;
import org.example.exceptions.*;
import org.example.repositories.GameRepository;
import org.example.utils.GameValidator;
import org.example.utils.MinesweeperGameUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GameService {
    private final MinesweeperGameUtils minesweeperGameUtils;
    private final GameRepository gameRepository;

    @Transactional
    public Game createGame(NewGameRequestDto newGameRequestDto) {
        GameValidator.validateMinesCount(newGameRequestDto);
        Game game = minesweeperGameUtils.createGameEntity(newGameRequestDto);
        minesweeperGameUtils.initGameFields(newGameRequestDto, game);
        return gameRepository.save(game);
    }

    @Transactional
    public Game makeTurn(GameTurnRequestDto gameTurnRequestDto){
        Game game = gameRepository.findById(gameTurnRequestDto.getGameId()).orElseThrow(
                () -> new GameNotFoundException("Game not found")
        );
        GameValidator.validateTurnData(game, gameTurnRequestDto);
        Game newGame = minesweeperGameUtils.openCell(gameTurnRequestDto.getRow(), gameTurnRequestDto.getCol(), game);
        gameRepository.save(newGame);
        return game;
    }
}
