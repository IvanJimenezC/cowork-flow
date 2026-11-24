package com.shipka.cowork_flow.shared.exception;


public class SpaceNotAvailableException extends RuntimeException {
    public SpaceNotAvailableException(String message) {
        super(message);
    }
}