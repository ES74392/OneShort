USE OneShort;
GO

CREATE TABLE fushat (
    id           BIGINT IDENTITY(1,1) PRIMARY KEY,
    emri         NVARCHAR(100) NOT NULL,
    qyteti       NVARCHAR(50)  NOT NULL,
    adresa       NVARCHAR(150) NOT NULL,
    cmimi_ore    DECIMAL(6,2)  NOT NULL,
    ora_hapjes   INT           NOT NULL,
    ora_mbylljes INT           NOT NULL,
    aktive       BIT           NOT NULL DEFAULT 1,
    CONSTRAINT ck_fushat_orari CHECK (ora_hapjes >= 0 AND ora_mbylljes <= 24 AND ora_hapjes < ora_mbylljes)
);
GO

CREATE TABLE terminet (
    id                   BIGINT IDENTITY(1,1) PRIMARY KEY,
    organizatori_id      BIGINT        NOT NULL,
    fusha_id             BIGINT        NOT NULL,
    fillimi              DATETIME2     NOT NULL,
    formati              VARCHAR(20)   NOT NULL,
    menyra_pranimit      VARCHAR(20)   NOT NULL,
    lojtare_te_siguruar  INT           NOT NULL,
    lojtare_te_pranuar   INT           NOT NULL DEFAULT 0,
    shenimi              NVARCHAR(200) NULL,
    gjendja              VARCHAR(20)   NOT NULL DEFAULT 'HAPUR',
    versioni             INT           NOT NULL DEFAULT 0,
    CONSTRAINT fk_terminet_organizatori FOREIGN KEY (organizatori_id) REFERENCES perdoruesit(id),
    CONSTRAINT fk_terminet_fusha FOREIGN KEY (fusha_id) REFERENCES fushat(id)
);
GO

-- Nje fushe nuk mund te kete dy termine aktive ne te njejten ore
CREATE UNIQUE INDEX ux_terminet_fusha_fillimi
    ON terminet (fusha_id, fillimi)
    WHERE gjendja <> 'ANULUAR';
GO
