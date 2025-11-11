package com.freund.exception;

/**
 * Iznimka za neispravan ili neočekivan unos.
 */
public class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super("Invalid input: " + message);
    }
}
