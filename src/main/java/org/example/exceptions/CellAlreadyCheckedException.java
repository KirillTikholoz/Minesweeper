package org.example.exceptions;

public class CellAlreadyCheckedException extends RuntimeException {
    public CellAlreadyCheckedException() {
        super("The cell has already been checked");
    }
    public CellAlreadyCheckedException(String message) {
        super(message);
    }
    public CellAlreadyCheckedException(String message, Throwable cause) {
        super(message, cause);
    }
    public CellAlreadyCheckedException(Throwable cause) {
        super(cause);
    }
}
