USE NswazwiBank;
GO


DROP TABLE IF EXISTS Transactions;
DROP TABLE IF EXISTS savings_accounts;
DROP TABLE IF EXISTS investment_accounts;
DROP TABLE IF EXISTS cheque_accounts;
DROP TABLE IF EXISTS Account;
DROP TABLE IF EXISTS Customer;
GO

CREATE TABLE Customer (
                          customer_id   INT IDENTITY(1,1) PRIMARY KEY,
                          type          VARCHAR(30)  NOT NULL DEFAULT 'Individual',
                          name          VARCHAR(100) NOT NULL,
                          address       VARCHAR(200) NOT NULL,
                          email         VARCHAR(100) NOT NULL UNIQUE,
                          phone_number  VARCHAR(8)   NOT NULL,
                          next_of_kin   VARCHAR(100) NOT NULL,
                          password_hash VARCHAR(200) NOT NULL
);
GO
CREATE TABLE Account (
                         account_number          INT IDENTITY(1000,1) PRIMARY KEY,
                         customer_id             INT           NOT NULL,
                         account_type            VARCHAR(20)   NOT NULL,      -- SAVINGS, CHEQUE or INVESTMENT
                         balance                 DECIMAL(15,2) NOT NULL DEFAULT 0,
                         start_date              DATE          NOT NULL DEFAULT GETDATE(),
                         principal               DECIMAL(15,2) NULL,          -- savings and investment
                         interest_rate           DECIMAL(6,3)  NULL,          -- savings and investment
                         term_months             INT           NULL,          -- savings and investment
                         maturity_date           AS DATEADD(MONTH, term_months, start_date),
                         minimum_opening_balance DECIMAL(15,2) NULL,          -- investment
                         company_name            VARCHAR(100)  NULL,          -- cheque
                         company_address         VARCHAR(200)  NULL,          -- cheque
                         FOREIGN KEY (customer_id) REFERENCES Customer(customer_id)
);
GO

CREATE TABLE Transactions (
                              transaction_id   INT IDENTITY(1,1) PRIMARY KEY,
                              account_number   INT           NOT NULL,
                              transaction_type VARCHAR(20)   NOT NULL,
                              amount           DECIMAL(15,2) NOT NULL,
                              description      VARCHAR(200)  NULL,
                              transaction_date DATETIME      NOT NULL DEFAULT GETDATE(),
                              FOREIGN KEY (account_number) REFERENCES Account(account_number)
);
GO


INSERT INTO Customer (name, address, email, phone_number, next_of_kin, password_hash)
VALUES ('Test Customer', 'Gaborone', 'test@example.com', '71234567', 'Test Kin', 'test-password');

INSERT INTO Account (customer_id, account_type, company_name, company_address)
VALUES (1, 'CHEQUE', 'Test Traders', 'Gaborone');

INSERT INTO Account (customer_id, account_type, balance, principal, interest_rate, term_months)
VALUES (1, 'SAVINGS', 1000, 1000, 5.000, 12);

INSERT INTO Transactions (account_number, transaction_type, amount, description)
VALUES (1001, 'DEPOSIT', 1000, 'First deposit');

SELECT * FROM Customer;
SELECT * FROM Account;
SELECT * FROM Transactions;
GO