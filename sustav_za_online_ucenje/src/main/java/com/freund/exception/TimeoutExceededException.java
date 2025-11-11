package com.freund.exception;

/**
 * Iznimka prekoračenja maksimalnog
 * dopuštenog vremena čekanja na unos podataka.
 */
public class TimeoutExceededException extends RuntimeException {
    public TimeoutExceededException(String message) {
        super("Timeout exceeded: " + message);
    }
}
