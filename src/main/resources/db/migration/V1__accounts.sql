-- V1__accounts.sql
CREATE TABLE ledger.accounts (
    id          UUID           PRIMARY KEY,
    owner_name  VARCHAR(255)   NOT NULL,
    currency    VARCHAR(3)     NOT NULL,
    balance     NUMERIC(19, 4) NOT NULL,
    version     BIGINT         NOT NULL DEFAULT 0,
    created_at  TIMESTAMPTZ     NOT NULL DEFAULT now(),
    updated_at  TIMESTAMPTZ     NOT NULL DEFAULT now(),

    CONSTRAINT accounts_balance_non_negative    CHECK ( balance >= 0 ),
    CONSTRAINT accounts_currency_format         CHECK ( currency ~ '^[A-Z]{3}$' ),
    CONSTRAINT accounts_owner_name_not_blank    CHECK ( length( btrim( owner_name )) > 0 )
);