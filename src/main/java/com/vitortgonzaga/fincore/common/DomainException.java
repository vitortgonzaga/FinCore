package com.vitortgonzaga.fincore.common;

public abstract class DomainException extends RuntimeException {
    public DomainException(String message) {
        super(message);
    }
}
