package org.example.demoescqrsaxon.commanapi.execptions;


public class AmountNegativeException extends RuntimeException {
    public AmountNegativeException(String message) {
        super(message);
    }
}