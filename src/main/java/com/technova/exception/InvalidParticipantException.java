package com.technova.exception;

/**
 * Checked exception thrown when participant registration values violate rules.
 *
 * @author Laksh Sham Davale
 * @version 1.0
 * @concept Custom checked exception: extends Exception to enforce caller handling of invalid registration data.
 */
public class InvalidParticipantException extends Exception {

    /**
     * Creates a new InvalidParticipantException with the specified detail message.
     *
     * @param message explanation of the validation failure
     */
    public InvalidParticipantException(String message) {
        super(message);
    }
}
