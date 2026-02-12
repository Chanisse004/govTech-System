package exception;

// Thrown when application ID is not found
public class ApplicationNotFoundException extends Exception {

    public ApplicationNotFoundException(String message) {
        super(message);
    }
}
