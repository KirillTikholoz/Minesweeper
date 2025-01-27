package org.example.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.configs.SecurityConfig;
import org.example.dtos.GameTurnRequestDto;
import org.example.dtos.NewGameRequestDto;
import org.example.entities.Game;
import org.example.exceptions.*;
import org.example.services.GameService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GameController.class)
@ContextConfiguration(classes = {
        GameController.class,
        SecurityConfig.class,
        GlobalExceptionHandler.class
})
public class GameControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;
    @MockBean
    private GameService gameService;

    @Test
    public void successfulCreateGameHandler() throws Exception {
        NewGameRequestDto newGameRequestDto = new NewGameRequestDto(4, 4, 4);
        String newGameRequestDtoJson = objectMapper.writeValueAsString(newGameRequestDto);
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
                {" ", " ", " ", " "}
        };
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

        when(gameService.createGame(newGameRequestDto)).thenReturn(game);

        mockMvc.perform(post("/new")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newGameRequestDtoJson))
                .andExpect(status().isCreated());
    }

    @Test
    public void createGameWithWidthOver30() throws Exception {
        NewGameRequestDto newGameRequestDto = new NewGameRequestDto(41, 4, 4);
        String newGameRequestDtoJson = objectMapper.writeValueAsString(newGameRequestDto);

        mockMvc.perform(post("/new")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newGameRequestDtoJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void createGameWithHeightOver30() throws Exception {
        NewGameRequestDto newGameRequestDto = new NewGameRequestDto(4, 52, 4);
        String newGameRequestDtoJson = objectMapper.writeValueAsString(newGameRequestDto);

        mockMvc.perform(post("/new")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newGameRequestDtoJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void createGameWithWidthLess2() throws Exception {
        NewGameRequestDto newGameRequestDto = new NewGameRequestDto(1, 4, 4);
        String newGameRequestDtoJson = objectMapper.writeValueAsString(newGameRequestDto);

        mockMvc.perform(post("/new")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newGameRequestDtoJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void createGameWithHeightLess2() throws Exception {
        NewGameRequestDto newGameRequestDto = new NewGameRequestDto(4, -3, 4);
        String newGameRequestDtoJson = objectMapper.writeValueAsString(newGameRequestDto);

        mockMvc.perform(post("/new")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newGameRequestDtoJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void createGameWithMinesMoreThanCellsException() throws Exception {
        NewGameRequestDto newGameRequestDto = new NewGameRequestDto(4, 4, 4);
        String newGameRequestDtoJson = objectMapper.writeValueAsString(newGameRequestDto);

        when(gameService.createGame(newGameRequestDto)).thenThrow(new MinesMoreThanCellsException());

        mockMvc.perform(post("/new")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newGameRequestDtoJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void successfulMakeTurnHandler() throws Exception {
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(1L, 0, 3);
        String gameTurnRequestDtoJson = objectMapper.writeValueAsString(gameTurnRequestDto);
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
                {" ", " ", "1", "0"}
        };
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

        when(gameService.makeTurn(gameTurnRequestDto)).thenReturn(game);

        mockMvc.perform(post("/turn")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(gameTurnRequestDtoJson))
                .andExpect(status().isOk());
    }

    @Test
    public void makeTurnWithNotPositiveId() throws Exception {
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(-1L, 0, 3);
        String gameTurnRequestDtoJson = objectMapper.writeValueAsString(gameTurnRequestDto);

        mockMvc.perform(post("/turn")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(gameTurnRequestDtoJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void makeTurnWithNullId() throws Exception {
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(null, 0, 3);
        String gameTurnRequestDtoJson = objectMapper.writeValueAsString(gameTurnRequestDto);

        mockMvc.perform(post("/turn")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(gameTurnRequestDtoJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void makeTurnWithRowOver30() throws Exception {
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(1L, 35, 3);
        String gameTurnRequestDtoJson = objectMapper.writeValueAsString(gameTurnRequestDto);

        mockMvc.perform(post("/turn")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(gameTurnRequestDtoJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void makeTurnWithColOver30() throws Exception {
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(1L, 3, 38);
        String gameTurnRequestDtoJson = objectMapper.writeValueAsString(gameTurnRequestDto);

        mockMvc.perform(post("/turn")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(gameTurnRequestDtoJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void makeTurnWithRowLess0() throws Exception {
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(1L, -3, 3);
        String gameTurnRequestDtoJson = objectMapper.writeValueAsString(gameTurnRequestDto);

        mockMvc.perform(post("/turn")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(gameTurnRequestDtoJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void makeTurnWithColLess0() throws Exception {
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(1L, 3, -4);
        String gameTurnRequestDtoJson = objectMapper.writeValueAsString(gameTurnRequestDto);

        mockMvc.perform(post("/turn")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(gameTurnRequestDtoJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void makeTurnWithGameNotFoundException() throws Exception {
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(1L, 3, 3);
        String gameTurnRequestDtoJson = objectMapper.writeValueAsString(gameTurnRequestDto);

        when(gameService.makeTurn(gameTurnRequestDto)).thenThrow(new GameNotFoundException());

        mockMvc.perform(post("/turn")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(gameTurnRequestDtoJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void makeTurnWithCellAlreadyCheckedException() throws Exception {
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(1L, 3, 3);
        String gameTurnRequestDtoJson = objectMapper.writeValueAsString(gameTurnRequestDto);

        when(gameService.makeTurn(gameTurnRequestDto)).thenThrow(new CellAlreadyCheckedException());

        mockMvc.perform(post("/turn")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(gameTurnRequestDtoJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void makeTurnWithGameCompletedException() throws Exception {
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(1L, 3, 3);
        String gameTurnRequestDtoJson = objectMapper.writeValueAsString(gameTurnRequestDto);

        when(gameService.makeTurn(gameTurnRequestDto)).thenThrow(new GameCompletedException());

        mockMvc.perform(post("/turn")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(gameTurnRequestDtoJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void makeTurnWithIncorrectCellException() throws Exception {
        GameTurnRequestDto gameTurnRequestDto = new GameTurnRequestDto(1L, 3, 3);
        String gameTurnRequestDtoJson = objectMapper.writeValueAsString(gameTurnRequestDto);

        when(gameService.makeTurn(gameTurnRequestDto)).thenThrow(new IncorrectCellException());

        mockMvc.perform(post("/turn")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(gameTurnRequestDtoJson))
                .andExpect(status().isBadRequest());
    }
}
