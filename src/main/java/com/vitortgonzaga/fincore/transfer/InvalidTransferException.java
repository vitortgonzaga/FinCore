package com.vitortgonzaga.fincore.transfer;

import com.vitortgonzaga.fincore.common.DomainException;

public class InvalidTransferException extends DomainException {
    public InvalidTransferException(String message) {
        super(message);
    }
}
