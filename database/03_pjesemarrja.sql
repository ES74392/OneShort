USE OneShort;
GO

CREATE TABLE pjesemarrjet (
    id          BIGINT IDENTITY(1,1) PRIMARY KEY,
    termini_id  BIGINT      NOT NULL,
    lojtari_id  BIGINT      NOT NULL,
    pozita      VARCHAR(20) NOT NULL,
    gjendja     VARCHAR(20) NOT NULL,
    derguar_me  DATETIME2   NOT NULL,
    CONSTRAINT fk_pjesemarrjet_termini FOREIGN KEY (termini_id) REFERENCES terminet(id),
    CONSTRAINT fk_pjesemarrjet_lojtari FOREIGN KEY (lojtari_id) REFERENCES perdoruesit(id),
    -- nje lojtar ka vetem nje kerkese per nje termin
    CONSTRAINT ux_pjesemarrjet UNIQUE (termini_id, lojtari_id)
);
GO
