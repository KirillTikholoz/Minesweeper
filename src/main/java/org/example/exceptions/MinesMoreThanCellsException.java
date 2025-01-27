package org.example.exceptions;

public class MinesMoreThanCellsException extends RuntimeException {
    public MinesMoreThanCellsException() {
        super("Mines more than cells");
    }
    public MinesMoreThanCellsException(String message) {
        super(message);
    }
    public MinesMoreThanCellsException(String message, Throwable cause) {
        super(message, cause);
    }
    public MinesMoreThanCellsException(Throwable cause) {
        super(cause);
    }
}
