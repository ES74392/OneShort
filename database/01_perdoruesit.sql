-- Krijon bazen, perdoruesin e bazes dhe tabelen e perdoruesve
IF DB_ID('OneShort') IS NULL
    CREATE DATABASE OneShort;
GO

USE OneShort;
GO

IF NOT EXISTS (SELECT 1 FROM sys.server_principals WHERE name = 'oneshort_app')
    CREATE LOGIN oneshort_app WITH PASSWORD = 'Termini2026!', CHECK_POLICY = OFF;
GO

IF NOT EXISTS (SELECT 1 FROM sys.database_principals WHERE name = 'oneshort_app')
    CREATE USER oneshort_app FOR LOGIN oneshort_app;
GO

ALTER ROLE db_datareader ADD MEMBER oneshort_app;
ALTER ROLE db_datawriter ADD MEMBER oneshort_app;
GO

CREATE TABLE perdoruesit (
    id          BIGINT IDENTITY(1,1) PRIMARY KEY,
    emri        NVARCHAR(50)  NOT NULL,
    mbiemri     NVARCHAR(50)  NOT NULL,
    email       NVARCHAR(100) NOT NULL UNIQUE,
    fjalekalimi VARCHAR(100)  NOT NULL,
    telefoni    VARCHAR(20)   NOT NULL,
    pozita      VARCHAR(20)   NOT NULL,
    roli        VARCHAR(20)   NOT NULL DEFAULT 'LOJTAR',
    CONSTRAINT ck_perdoruesit_pozita CHECK (pozita IN ('PORTIER', 'MBROJTES', 'MESFUSHOR', 'SULMUES')),
    CONSTRAINT ck_perdoruesit_roli CHECK (roli IN ('LOJTAR', 'ADMIN'))
);
GO
