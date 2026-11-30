CREATE TABLE bankAccounts (
    account_id INT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    account_number VARCHAR(20) NOT NULL UNIQUE,
    balance DECIMAL(12,2),
    status VARCHAR(20) DEFAULT 'Active'
);


INSERT INTO bank_accounts (account_id, customer_name, account_number, balance)
VALUES
(401, 'Suresh Kumar', 'ACC10001', 25000.00),
(402, 'Anitha Devi', 'ACC10002', 45000.00),
(403, 'Mohan Raj', 'ACC10003', 18000.00);

SELECT * FROM bank_accounts;



PROBLEM STATEMENT
A bank has a bank_accounts table to maintain customer account details. The table contains the
account ID, customer name, account number, balance, and account status.
The account_id is the primary key, and the account_number must be unique.
The bank wants to register three new accounts. The status should be automatically assigned as
Active using the default value defined in the table.
TABLE STRUCTURE
Table: bank_accounts
Constraint Column Data Type
PK account_id int
NN customer_name varchar(100)
NN UQ account_number varchar(20)
— balance decimal(12,2)
DF status varchar(20)
DF: status = Active;

TASK
Write SQL statements to insert the following three account records into the bank_accounts table.
The status column should not be explicitly specified so that its default value is applied.
account_id customer_name account_number balance
401 Suresh Kumar ACC10001 25000.00
402 Anitha Devi ACC10002 45000.00
403 Mohan Raj ACC10003 18000.00
