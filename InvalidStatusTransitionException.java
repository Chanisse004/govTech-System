package exception;

// Thrown when trying to approve/reject an application incorrectly
public class InvalidStatusTransitionException extends Exception {

    public InvalidStatusTransitionException(String message) {
        super(message);
    }
}
