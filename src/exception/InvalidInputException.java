package exception;

// CUSTOM EXCEPTION: thrown when the player's name or age is not acceptable.
public class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);   // the friendly message shown to the player
    }
}
