package org.example.exceptions;

public class GameCompletedException extends RuntimeException {
    public GameCompletedException() {
        super("The game is already completed");
    }
    public GameCompletedException(String message) {
        super(message);
    }
    public GameCompletedException(String message, Throwable cause) {
        super(message, cause);
    }
    public GameCompletedException(Throwable cause) {
        super(cause);
    }
}
