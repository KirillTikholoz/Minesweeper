package org.example.exceptions;

public class IncorrectCellException extends RuntimeException {
    public IncorrectCellException() {
        super("Row or column incorrect");
    }
    public IncorrectCellException(String message) {
        super(message);
    }
    public IncorrectCellException(String message, Throwable cause) {
        super(message, cause);
    }
    public IncorrectCellException(Throwable cause) {
        super(cause);
    }
}
