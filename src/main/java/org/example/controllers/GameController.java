package org.example.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dtos.ErrorResponseDto;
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
@Tag(name = "Game API")
public class GameController {
    private final GameService gameService;

    @Operation(summary = "Начало новой игры")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Игра успешно создана",
                    content = @Content(schema = @Schema(implementation = GameInfoResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Ошибка запроса или некорректное действие",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))),
    })
    @PostMapping("/new")
    public ResponseEntity<GameInfoResponseDto> createNewGame(@RequestBody @Valid NewGameRequestDto newGameRequestDto){
        Game newGame = gameService.createGame(newGameRequestDto);

        return new ResponseEntity<>(
                new GameInfoResponseDto(newGame),
                HttpStatus.CREATED
        );
    }

    @Operation(summary = "Ход пользователя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ход успешно сделан",
                    content = @Content(schema = @Schema(implementation = GameInfoResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Ошибка запроса или некорректное действие",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))),
    })
    @PostMapping("/turn")
    public ResponseEntity<GameInfoResponseDto> makeNewTurn(@RequestBody @Valid GameTurnRequestDto gameTurnRequestDto){
        Game game = gameService.makeTurn(gameTurnRequestDto);

        return new ResponseEntity<>(
                new GameInfoResponseDto(game),
                HttpStatus.OK
        );
    }
}
