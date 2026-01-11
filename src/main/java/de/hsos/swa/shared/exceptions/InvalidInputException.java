package de.hsos.swa.shared.exceptions;

/**
 * Exception thrown when invalid input is provided.
 *
 * @author Mohammed Al-ozair
 */
public class InvalidInputException extends RuntimeException {
    /**
     * Constructs a new InvalidInputException with the specified error message.
     *
     * @param message The detail message explaining the invalid input.
     */
    public InvalidInputException(String message) {
        super(message);
    }
}