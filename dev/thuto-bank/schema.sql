CREATE TABLE account (
                         id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         owner          VARCHAR(50)    NOT NULL,
                         account_number VARCHAR(10)    NOT NULL UNIQUE,
                         name           VARCHAR(50)    NOT NULL,
                         balance        NUMERIC(19, 2) NOT NULL CHECK (balance >= 0)
);

INSERT INTO account (owner, account_number, name, balance) VALUES
                                                               ('Thandi', '1000000001', 'Main account',   5000.00),
                                                               ('Thandi', '1000000002', 'Emergency fund', 1500.00),
                                                               ('Sipho',  '1000000003', 'Main account',   1000.00);