package org.example.controllers;

import lombok.extern.slf4j.Slf4j;
import org.example.dtos.ErrorResponseDto;
import org.example.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> incorrectDataExceptionHandler(Exception ex) {
        log.error(ex.getMessage());
        return new ResponseEntity<>(
                new ErrorResponseDto("Переданы неверные данные"),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(MinesMoreThanCellsException.class)
    public ResponseEntity<ErrorResponseDto> minesExceptionHandler(Exception ex) {
        log.error(ex.getMessage());
        return new ResponseEntity<>(
                new ErrorResponseDto("Мин больше положенного"),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(GameNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> gameNotFoundExceptionHandler(Exception ex) {
        log.error(ex.getMessage());
        return new ResponseEntity<>(
                new ErrorResponseDto("Игра с данным id не найдена"),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(CellAlreadyCheckedException.class)
    public ResponseEntity<ErrorResponseDto> cellAlreadyCheckedExceptionHandler(Exception ex) {
        log.error(ex.getMessage());
        return new ResponseEntity<>(
                new ErrorResponseDto("Данная ячейка уже открыта"),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(GameCompletedException.class)
    public ResponseEntity<ErrorResponseDto> gameCompletedExceptionHandler(Exception ex) {
        log.error(ex.getMessage());
        return new ResponseEntity<>(
                new ErrorResponseDto("Данная игра уже завершена"),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(IncorrectCellException.class)
    public ResponseEntity<ErrorResponseDto> incorrectCellExceptionHandler(Exception ex) {
        log.error(ex.getMessage());
        return new ResponseEntity<>(
                new ErrorResponseDto("Координата ячейки больше допустимого значения"),
                HttpStatus.BAD_REQUEST
        );
    }

}
