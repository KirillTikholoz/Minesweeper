package org.example.controllers;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.description.GameControllerApi;
import org.example.dtos.GameInfoResponseDto;
import org.example.dtos.GameTurnRequestDto;
import org.example.dtos.NewGameRequestDto;
import org.example.entities.Game;
import org.example.services.GameService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class GameController implements GameControllerApi {
    private final GameService gameService;

    @PostMapping("/new")
    public ResponseEntity<GameInfoResponseDto> createNewGame(@RequestBody @Valid NewGameRequestDto newGameRequestDto){
        Game newGame = gameService.createGame(newGameRequestDto);

        return new ResponseEntity<>(
                new GameInfoResponseDto(newGame),
                HttpStatus.CREATED
        );
    }

    @PostMapping("/turn")
    public ResponseEntity<GameInfoResponseDto> makeNewTurn(@RequestBody @Valid GameTurnRequestDto gameTurnRequestDto){
        Game game = gameService.makeTurn(gameTurnRequestDto);

        return new ResponseEntity<>(
                new GameInfoResponseDto(game),
                HttpStatus.OK
        );
    }
}
