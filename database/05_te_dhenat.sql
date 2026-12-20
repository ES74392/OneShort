-- Te dhena shembull per prezantim. Fjalekalimi per te gjithe: futboll123
USE OneShort;
GO

DECLARE @fjalekalimi VARCHAR(100) = '$2a$10$5roAjULoFyioZ7YwrYdVL.siceIpMvSp8e.UxrMBTmnqe7jhydLAW';

INSERT INTO perdoruesit (emri, mbiemri, email, fjalekalimi, telefoni, pozita, roli) VALUES
    (N'Admin',  N'OneShort', 'admin@oneshort.com',  @fjalekalimi, '044000000', 'MESFUSHOR', 'ADMIN'),
    (N'Enis',   N'Shehu',    'enis@oneshort.com',   @fjalekalimi, '044111111', 'SULMUES',   'LOJTAR'),
    (N'Sami',   N'Mehmeti',  'sami@oneshort.com',   @fjalekalimi, '044222222', 'MBROJTES',  'LOJTAR'),
    (N'Ensar',  N'Rudi',     'ensar@oneshort.com',  @fjalekalimi, '044333333', 'MESFUSHOR', 'LOJTAR'),
    (N'Arben',  N'Krasniqi', 'arben@oneshort.com',  @fjalekalimi, '045444444', 'PORTIER',   'LOJTAR'),
    (N'Driton', N'Berisha',  'driton@oneshort.com', @fjalekalimi, '049555555', 'SULMUES',   'LOJTAR');

-- Fushat jane reale (Google Maps, dhjetor 2026). Cmimet jane te peraferta, orari kur nuk dihej eshte 10-24.
INSERT INTO fushat (emri, qyteti, adresa, cmimi_ore, ora_hapjes, ora_mbylljes) VALUES
    (N'Fusha Sportive Shllaku',             N'Gjakovë',   N'Rr. Tirana',                          25.00,  8, 24),
    (N'Fusha Sportive Derbi',               N'Prishtinë', N'Rr. Sheshi i Arbërit 68',             30.00, 10, 24),
    (N'Fusha Sportive Profootball',         N'Prishtinë', N'Rr. Nexhat Fetahu',                   30.00, 10, 24),
    (N'Ylli House of Sports',               N'Prishtinë', N'Rr. Qemajl Stafa',                    30.00,  0, 24),
    (N'Fusha e futbollit te Femi Agani',    N'Pejë',      N'Rr. Femi Agani',                      25.00, 10, 24),
    (N'Fusha 04',                           N'Prizren',   N'Korishë',                             25.00, 10, 24),
    (N'Arena Sport Arbanë',                 N'Prizren',   N'Arbanë',                              25.00, 10, 24),
    (N'Andi Sport',                         N'Gjilan',    N'Rr. Ruzhdi Kastrati',                 25.00,  0, 24),
    (N'Fusha e futbollit te Spitali',       N'Gjilan',    N'Rr. Murat Kryeziu',                   25.00, 16, 24),
    (N'Mercedes Arena',                     N'Ferizaj',   N'Ferizaj',                             25.00, 10, 24),
    (N'Fusha e futbollit EuroSport te Xheki', N'Mitrovicë', N'Rr. Nezir Zasella',                 25.00, 10, 24),
    (N'Fusha Sportive Pro Football 3',      N'Prishtinë', N'Rr. Vjosa, Bërnicë e Poshtme',        30.00, 10, 24);

DECLARE @sot DATETIME2 = CAST(CAST(GETDATE() AS DATE) AS DATETIME2);

INSERT INTO terminet (organizatori_id, fusha_id, fillimi, formati, menyra_pranimit, lojtare_te_siguruar, lojtare_te_pranuar, shenimi, gjendja) VALUES
    (2, 1, DATEADD(HOUR, 20, DATEADD(DAY, 1, @sot)), 'PESE',    'ME_MIRATIM', 8, 1, N'Na duhet një portier.', 'HAPUR'),
    (4, 2, DATEADD(HOUR, 21, DATEADD(DAY, 1, @sot)), 'PESE',    'AUTOMATIK',  7, 0, N'Lojë miqësore, të gjithë të mirëseardhur.', 'HAPUR'),
    (5, 3, DATEADD(HOUR, 19, DATEADD(DAY, 2, @sot)), 'GJASHTE', 'ME_MIRATIM', 10, 0, NULL, 'HAPUR'),
    (6, 6, DATEADD(HOUR, 18, DATEADD(DAY, 2, @sot)), 'SHTATE',  'AUTOMATIK',  11, 0, N'Sillni fanella të bardha.', 'HAPUR'),
    (3, 4, DATEADD(HOUR, 20, DATEADD(DAY, 4, @sot)), 'PESE',    'AUTOMATIK',  9, 0, NULL, 'HAPUR'),
    (5, 5, DATEADD(HOUR, 17, DATEADD(DAY, 5, @sot)), 'GJASHTE', 'ME_MIRATIM', 8, 0, N'Lojë për nivel mesatar.', 'HAPUR');

INSERT INTO pjesemarrjet (termini_id, lojtari_id, pozita, gjendja, derguar_me) VALUES
    (1, 4, 'MESFUSHOR', 'PRANUAR',   GETDATE()),
    (1, 5, 'PORTIER',   'NE_PRITJE', GETDATE());

INSERT INTO njoftimet (marresi_id, termini_id, lloji, mesazhi, krijuar_me) VALUES
    (2, 1, 'KERKESE_E_RE',    N'Arben Krasniqi kërkon të luajë në terminin tënd.', GETDATE()),
    (4, 1, 'KERKESA_U_PRANUA', N'Je pranuar në terminin te Fusha Sportive Shllaku.', GETDATE());
GO
