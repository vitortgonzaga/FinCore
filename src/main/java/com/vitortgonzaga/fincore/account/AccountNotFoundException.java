package com.vitortgonzaga.fincore.account;

import com.vitortgonzaga.fincore.common.DomainException;

import java.util.UUID;

public class AccountNotFoundException extends DomainException {

    public AccountNotFoundException(UUID accountId) {
        super("Account not found: " + accountId);
    }
}
