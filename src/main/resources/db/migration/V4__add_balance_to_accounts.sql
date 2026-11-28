ALTER TABLE accounts
    ADD balance NUMERIC(19, 2) NOT NULL CHECK (balance >= 0) DEFAULT 0