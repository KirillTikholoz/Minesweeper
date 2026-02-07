package org.example.description;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.dtos.ErrorResponseDto;
import org.example.dtos.GameInfoResponseDto;
import org.example.dtos.GameTurnRequestDto;
import org.example.dtos.NewGameRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

@Tag(name = "Game API")
public interface GameControllerApi {
    @Operation(summary = "Начало новой игры")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Игра успешно создана",
                    content = @Content(schema = @Schema(implementation = GameInfoResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Ошибка запроса или некорректное действие",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))),
    })
    ResponseEntity<GameInfoResponseDto> createNewGame(@RequestBody @Valid NewGameRequestDto newGameRequestDto);

    @Operation(summary = "Ход пользователя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ход успешно сделан",
                    content = @Content(schema = @Schema(implementation = GameInfoResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Ошибка запроса или некорректное действие",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))),
    })
    ResponseEntity<GameInfoResponseDto> makeNewTurn(@RequestBody @Valid GameTurnRequestDto gameTurnRequestDto);
}
