package org.example.demoescqrsaxon.commanapi.execptions;


public class BallanceInsufficientException extends RuntimeException {
    public BallanceInsufficientException(String message) {
        super(message);
    }
}