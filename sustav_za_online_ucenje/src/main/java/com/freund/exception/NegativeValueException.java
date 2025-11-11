package com.freund.exception;

/**
 * Iznimka za korištenje negativne vrijednosti
 * u kontekstu gdje je to nedopušteno (npr. cijena, dob, količina).
 */
public class NegativeValueException extends RuntimeException {
    public NegativeValueException(String message, int value) {
        super("Negative value (" + value + "): " + message);
    }
}
