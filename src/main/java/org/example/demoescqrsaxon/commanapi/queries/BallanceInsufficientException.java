package org.example.demoescqrsaxon.commanapi.queries;

public class BallanceInsufficientException extends RuntimeException {
    public BallanceInsufficientException(String message) {
        super(message);
    }
}