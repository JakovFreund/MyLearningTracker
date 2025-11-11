package com.freund.exception;

/**
 * Iznimka kod nedostatka obaveznog podatka prilikom
 * unosa entiteta (npr. ime korisnika ili naziv tečaja).
 */
public class MissingDataException extends Exception {
    public MissingDataException(String message) {
        super("Missing data: " + message);
    }
}
