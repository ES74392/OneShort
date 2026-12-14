USE OneShort;
GO

CREATE TABLE njoftimet (
    id          BIGINT IDENTITY(1,1) PRIMARY KEY,
    marresi_id  BIGINT        NOT NULL,
    termini_id  BIGINT        NOT NULL,
    lloji       VARCHAR(30)   NOT NULL,
    mesazhi     NVARCHAR(300) NOT NULL,
    lexuar      BIT           NOT NULL DEFAULT 0,
    krijuar_me  DATETIME2     NOT NULL,
    CONSTRAINT fk_njoftimet_marresi FOREIGN KEY (marresi_id) REFERENCES perdoruesit(id),
    CONSTRAINT fk_njoftimet_termini FOREIGN KEY (termini_id) REFERENCES terminet(id)
);
GO

CREATE INDEX ix_njoftimet_marresi ON njoftimet (marresi_id, lexuar);
GO
