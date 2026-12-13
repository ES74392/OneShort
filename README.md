# OneShort

Faqe për caktimin e termineve të futbollit në Kosovë. Organizatori e cakton terminin, shkruan sa lojtarë i mungojnë, ndërsa lojtarët e tjerë kërkojnë të bashkohen.

Projekt në lëndën Dizajni i Sistemit të Softuerit, Kolegji UBT, 2026.

## Tabela e përgjegjësive

| Anëtari | Moduli | Paketat / klasat |
|---|---|---|
| Sami Mehmeti | Terminet | `presentation/terminet`, `business/terminet`, `data/terminet`, `frontend/src/terminet` |
| Enis Shehu | Pjesëmarrja | `presentation/pjesemarrja`, `business/pjesemarrja`, `data/pjesemarrja`, `frontend/src/pjesemarrja` |
| Ensar Rudi | Njoftimet | `presentation/njoftimet`, `business/njoftimet`, `business/ngjarjet`, `data/njoftimet`, `frontend/src/njoftimet` |
| Të gjithë | Puna e përbashkët | paketat `perbashket` dhe `perdoruesit`, folderët `database` dhe `docs` |

## Arkitektura

Stili shtresor: prezantimi, logjika e biznesit, qasja në të dhëna. Një shtresë thërret vetëm shtresën poshtë saj.

## Teknologjitë

- React (Vite)
- Java 17, Spring Boot
- SQL Server

## Si startohet

1. Në SQL Server Management Studio ekzekutohen skriptat në `database`, nga 01 deri te 05.
2. Folderi `backend` hapet në IntelliJ IDEA dhe startohet `OneShortApplication`.
3. Në folderin `frontend`:

```
npm.cmd install
npm.cmd run dev
```

4. Faqja hapet në http://localhost:5173

Llogari për provë: `enis@oneshort.com`, `sami@oneshort.com`, `ensar@oneshort.com`, `admin@oneshort.com`. Fjalëkalimi për të gjitha: `futboll123`.