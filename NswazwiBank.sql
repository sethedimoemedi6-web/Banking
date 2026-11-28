-- Nswazwi Village Community Bank - database
-- Run the whole script in SSMS: New Query, paste, Execute.

CREATE DATABASE NswazwiBank;
GO

--USE NswazwiBank;
GO

-- ===== Customer class =====
CREATE TABLE Customer (
    customer_id   INT IDENTITY(1,1) PRIMARY KEY,
    type          VARCHAR(30)  NOT NULL,
    name          VARCHAR(100) NOT NULL,
    address       VARCHAR(200) NOT NULL,
    email         VARCHAR(100) NOT NULL UNIQUE,
    phone_number  VARCHAR(8)   NOT NULL,
    next_of_kin   VARCHAR(100) NOT NULL,
    password_hash VARCHAR(200) NOT NULL
);
GO

-- ===== Account class (the fields every account has) =====
CREATE TABLE account (
    account_number VARCHAR(20)   PRIMARY KEY,
    customer_id    INT           NOT NULL,
    owner_name     VARCHAR(100)  NOT NULL,
    owner_id       VARCHAR(30)   NOT NULL,
    balance        DECIMAL(15,2) NOT NULL,
    account_type   VARCHAR(20)   NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customer(customer_id)
);
GO

-- ===== SavingsAccount class (extra fields only) =====
CREATE TABLE savings_accounts (
    account_number VARCHAR(20)   PRIMARY KEY,
    start_date     DATE          NOT NULL,
    maturity_date  DATE          NOT NULL,
    principal      DECIMAL(15,2) NOT NULL,
    interest_rate  DECIMAL(6,3)  NOT NULL,
    term_months    INT           NOT NULL,
    FOREIGN KEY (account_number) REFERENCES accounts(account_number)
);
GO

-- ===== InvestmentAccount class (extra fields only) =====
CREATE TABLE investment_accounts (
    account_number          VARCHAR(20)   PRIMARY KEY,
    principal               DECIMAL(15,2) NOT NULL,
    interest_rate           DECIMAL(6,3)  NOT NULL,
    minimum_opening_balance DECIMAL(15,2) NOT NULL,
    term_months             INT           NOT NULL,
    start_date              DATE          NOT NULL,
    FOREIGN KEY (account_number) REFERENCES accounts(account_number)
);
GO

-- ===== ChequeAccount class (extra fields only) =====
CREATE TABLE cheque_accounts (
    account_number  VARCHAR(20)  PRIMARY KEY,
    company_name    VARCHAR(100) NOT NULL,
    company_address VARCHAR(200) NOT NULL,
    FOREIGN KEY (account_number) REFERENCES accounts(account_number)
);
GO

-- ===== Transaction (every deposit or transfer) =====
CREATE TABLE transactions (
    transaction_id   INT IDENTITY(1,1) PRIMARY KEY,
    account_number   VARCHAR(20)   NOT NULL,
    transaction_type VARCHAR(20)   NOT NULL,
    amount           DECIMAL(15,2) NOT NULL,
    description      VARCHAR(200),
    transaction_date DATETIME      NOT NULL DEFAULT GETDATE(),
    FOREIGN KEY (account_number) REFERENCES accounts(account_number)
);
GO
Select * From Customer