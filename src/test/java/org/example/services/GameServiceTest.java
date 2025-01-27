package org.example.services;

import org.example.dtos.GameTurnRequestDto;
import org.example.dtos.NewGameRequestDto;
import org.example.entities.Game;
import org.example.exceptions.*;
import org.example.repositories.GameRepository;
import org.example.utils.MinesweeperGameUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GameServiceTest {
    @Mock
    private GameRepository gameRepository;
    @Mock
    private MinesweeperGameUtils minesweeperGameUtils;
    @InjectMocks
    private  GameService gameService;

    @Test
    public void successfulCreateGame(){
        String[][] mainField = {
                {"M", "2", "0", "0"},
                {"M", "2", "0", "0"},
                {"3", "3", "1", "0"},
                {"M", "M", "1", "0"},
        };
        String[][] maskField = {
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
        };
        NewGameRequestDto newGameRequestDto = new NewGameRequestDto(4, 4, 4);
        Game game = new Game(
                null,
                4,
                4,
                4,
                false,
                12,
                mainField,
                maskField
        );

        when(minesweeperGameUtils.initField(
                newGameRequestDto.getWidth(),
                newGameRequestDto.getHeight(),
                newGameRequestDto.getMinesCount()
        )).thenReturn(mainField);
        when(minesweeperGameUtils.createMask(
                newGameRequestDto.getWidth(),
                newGameRequestDto.getHeight()
        )).thenReturn(maskField);

        gameService.createGame(newGameRequestDto);
        verify(gameRepository).save(game);
    }

    @Test
    public void createGameWithMinesMoreThanCellsException(){
        NewGameRequestDto newGameRequestDto = new NewGameRequestDto(4, 4, 17);

        Assertions.assertThrows(MinesMoreThanCellsException.class, () ->
                gameService.createGame(newGameRequestDto));
    }

    @Test
    public void successfulMakeTurn(){
        String[][] mainField = {
                {"M", "2", "0", "0"},
                {"M", "2", "0", "0"},
                {"3", "3", "1", "0"},
                {"M", "M", "1", "0"},
        };
        String[][] maskField = {
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
        };
        String[][] maskFieldAfterTurn = {
                {" ", "2", "0", "0"},
                {" ", "2", "0", "0"},
                {" ", "3", "1", "0"},
                {" ", " ", "1", "0"},
        };
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(1L, 0, 3);
        Game game = new Game(
                1L,
                4,
                4,
                4,
                false,
                12,
                mainField,
                maskField
        );
        Game gameAfterTurn = new Game(
                1L,
                4,
                4,
                4,
                false,
                12,
                mainField,
                maskFieldAfterTurn
        );

        when(gameRepository.findById(1L)).thenReturn(Optional.of(game));
        when(minesweeperGameUtils.openCell(gameTurnRequestDto.getRow(), gameTurnRequestDto.getCol(), game))
                .thenReturn(gameAfterTurn);

        gameService.makeTurn(gameTurnRequestDto);
        verify(gameRepository).save(gameAfterTurn);
    }

    @Test
    public void makeTurnWithGameNotFoundException(){
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(1L, 0, 3);

        when(gameRepository.findById(1L)).thenReturn(Optional.empty());

        Assertions.assertThrows(GameNotFoundException.class, () ->
                gameService.makeTurn(gameTurnRequestDto));
    }

    @Test
    public void makeTurnWithIncorrectCellExceptionCol(){
        String[][] mainField = {
                {"M", "2", "0", "0"},
                {"M", "2", "0", "0"},
                {"3", "3", "1", "0"},
                {"M", "M", "1", "0"},
        };
        String[][] maskField = {
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
        };
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(1L, 5, 3);
        Game game = new Game(
                1L,
                4,
                4,
                4,
                false,
                12,
                mainField,
                maskField
        );

        when(gameRepository.findById(1L)).thenReturn(Optional.of(game));

        Assertions.assertThrows(IncorrectCellException.class, () ->
                gameService.makeTurn(gameTurnRequestDto));
    }

    @Test
    public void makeTurnWithIncorrectCellExceptionRow(){
        String[][] mainField = {
                {"M", "2", "0", "0"},
                {"M", "2", "0", "0"},
                {"3", "3", "1", "0"},
                {"M", "M", "1", "0"},
        };
        String[][] maskField = {
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
        };
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(1L, 3, 7);
        Game game = new Game(
                1L,
                4,
                4,
                4,
                false,
                12,
                mainField,
                maskField
        );

        when(gameRepository.findById(1L)).thenReturn(Optional.of(game));

        Assertions.assertThrows(IncorrectCellException.class, () ->
                gameService.makeTurn(gameTurnRequestDto));
    }

    @Test
    public void makeTurnWithGameCompletedException(){
        String[][] mainField = {
                {"M", "2", "0", "0"},
                {"M", "2", "0", "0"},
                {"3", "3", "1", "0"},
                {"M", "M", "1", "0"},
        };
        String[][] maskField = {
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
                {" ", " ", " ", " "},
        };
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(1L, 3, 2);
        Game game = new Game(
                1L,
                4,
                4,
                4,
                true,
                12,
                mainField,
                maskField
        );

        when(gameRepository.findById(1L)).thenReturn(Optional.of(game));

        Assertions.assertThrows(GameCompletedException.class, () ->
                gameService.makeTurn(gameTurnRequestDto));
    }

    @Test
    public void makeTurnWithCellAlreadyCheckedException(){
        String[][] mainField = {
                {"M", "2", "0", "0"},
                {"M", "2", "0", "0"},
                {"3", "3", "1", "0"},
                {"M", "M", "1", "0"},
        };
        String[][] maskField = {
                {" ", "2", "0", "0"},
                {" ", "2", "0", "0"},
                {" ", "3", "1", "0"},
                {" ", " ", "1", "0"},
        };
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(1L, 0, 3);
        Game game = new Game(
                1L,
                4,
                4,
                4,
                false,
                12,
                mainField,
                maskField
        );

        when(gameRepository.findById(1L)).thenReturn(Optional.of(game));

        Assertions.assertThrows(CellAlreadyCheckedException.class, () ->
                gameService.makeTurn(gameTurnRequestDto));
    }
}
