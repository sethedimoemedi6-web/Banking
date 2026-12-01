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


INSERT INTO Customer (type, name, address, email, phone_number, next_of_kin, password_hash)
VALUES
    ('Individual', 'Kabo Mothibi',          'Block 8, Gaborone',         'kabo.mothibi@gmail.com',      '71234501', 'Lorato Mothibi',  'Pass1234'),
    ('Individual', 'Neo Kgosi',             'Extension 12, Francistown', 'neo.kgosi@gmail.com',         '72345602', 'Mpho Kgosi',      'Pass1234'),
    ('Individual', 'Thato Seretse',         'Ward 3, Mochudi',           'thato.seretse@gmail.com',     '73456703', 'Kagiso Seretse',  'Pass1234'),
    ('Individual', 'Lesedi Phiri',          'Sedie Ward, Maun',          'lesedi.phiri@gmail.com',      '74567804', 'Bontle Phiri',    'Pass1234'),
    ('Individual', 'Tebogo Molefe',         'Ward 2, Kanye',             'tebogo.molefe@gmail.com',     '75678905', 'Dikeledi Molefe', 'Pass1234'),
    ('Individual', 'Boitumelo Ramotswa',    'Phakalane, Gaborone',       'boitumelo.ramotswa@gmail.com','76789006', 'Tumelo Ramotswa', 'Pass1234'),
    ('Individual', 'Masego Modise',         'Ward 5, Serowe',            'masego.modise@gmail.com',     '77890107', 'Oratile Modise',  'Pass1234'),
    ('Individual', 'Tshepo Mokgosi',        'Block 4, Palapye',          'tshepo.mokgosi@gmail.com',    '71901208', 'Naledi Mokgosi',  'Pass1234'),
    ('Organisation',   'Kgalagadi Supplies (Pty) Ltd', 'Plot 55, Lobatse',   'info@kgalagadisupplies.com', '73123409', 'Director: Onkabetse Gaolathe', 'Pass1234'),
    ('Individual', 'Keabetswe Sebina',      'Ward 6, Jwaneng',           'keabetswe.sebina@gmail.com',  '74234510', 'Mosa Sebina',     'Pass1234');
GO
--savings
INSERT INTO Account (customer_id, account_type, balance, principal, interest_rate, term_months)
VALUES
    ((SELECT customer_id FROM Customer WHERE email = 'kabo.mothibi@gmail.com'),       'SAVINGS', 12500.00, 10000.00, 0.5, 12),
    ((SELECT customer_id FROM Customer WHERE email = 'neo.kgosi@gmail.com'),          'SAVINGS',  5200.00,  5000.00, 0.5,  6),
    ((SELECT customer_id FROM Customer WHERE email = 'lesedi.phiri@gmail.com'),       'SAVINGS',  3000.00,  3000.00, 0.5, 12),
    ((SELECT customer_id FROM Customer WHERE email = 'tebogo.molefe@gmail.com'),      'SAVINGS',   860.25,   800.00, 0.5,  6),
    ((SELECT customer_id FROM Customer WHERE email = 'boitumelo.ramotswa@gmail.com'), 'SAVINGS', 20000.00, 20000.00, 0.5, 24),
    ((SELECT customer_id FROM Customer WHERE email = 'tshepo.mokgosi@gmail.com'),     'SAVINGS', 15750.00, 15000.00, 0.5, 18),
    ((SELECT customer_id FROM Customer WHERE email = 'keabetswe.sebina@gmail.com'),   'SAVINGS',  2300.00,  2000.00, 0.5, 12);
GO

--cheque
INSERT INTO Account (customer_id, account_type, balance, company_name, company_address)
VALUES
    ((SELECT customer_id FROM Customer WHERE email = 'neo.kgosi@gmail.com'),          'CHEQUE',  8300.50, 'Pula Traders (Pty) Ltd',          'Plot 1204, Francistown'),
    ((SELECT customer_id FROM Customer WHERE email = 'lesedi.phiri@gmail.com'),       'CHEQUE', 15420.75, 'Okavango Guide Services (Pty) Ltd', 'Riverside, Maun'),
    ((SELECT customer_id FROM Customer WHERE email = 'boitumelo.ramotswa@gmail.com'), 'CHEQUE', 42100.00, 'Ramotswa Consulting (Pty) Ltd',   'Fairgrounds, Gaborone'),
    ((SELECT customer_id FROM Customer WHERE email = 'masego.modise@gmail.com'),      'CHEQUE',  9875.00, 'Tswana Building Supplies (Pty) Ltd', 'Industrial Site, Serowe'),
    ((SELECT customer_id FROM Customer WHERE email = 'info@kgalagadisupplies.com'), 'CHEQUE', 128000.00, 'Kgalagadi Supplies (Pty) Ltd', 'Plot 55, Lobatse');
GO

-- ===== Investment accounts (interest_rate is a percent: 8.500 means 8.5%) =====
INSERT INTO Account (customer_id, account_type, balance, principal, interest_rate, term_months, minimum_opening_balance)
VALUES
    ((SELECT customer_id FROM Customer WHERE email = 'thato.seretse@gmail.com'),      'INVESTMENT',  25000.00,  25000.00, 8.500, 24, 500),
    ((SELECT customer_id FROM Customer WHERE email = 'boitumelo.ramotswa@gmail.com'), 'INVESTMENT',  50000.00,  50000.00, 9.000, 36, 500),
    ((SELECT customer_id FROM Customer WHERE email = 'tshepo.mokgosi@gmail.com'),     'INVESTMENT',  10000.00,  10000.00, 7.500, 12, 500),
    ((SELECT customer_id FROM Customer WHERE email = 'info@kgalagadisupplies.com'), 'INVESTMENT', 100000.00, 100000.00, 9.500, 36, 500);
GO

-- to linga maduo papa
SELECT c.customer_id, c.name, c.address,
       a.account_number, a.account_type, a.balance, a.maturity_date
FROM Customer c
         JOIN Account a ON a.customer_id = c.customer_id
ORDER BY c.customer_id, a.account_number;
GO

--
GO