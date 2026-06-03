CREATE DATABASE bankdb;

USE bankdb;

CREATE TABLE accounts (
    account_id INT PRIMARY KEY,
    account_name VARCHAR(50),
    balance DOUBLE
);

INSERT INTO accounts VALUES
(1, 'Alice', 10000),
(2, 'Bob', 5000);