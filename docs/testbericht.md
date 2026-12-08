# Testbericht GamesLibrary-Backend

**Datum:** 08.12.2026  
**Verfasser:** [Name einfügen] – Testverantwortlicher  
**Commit:** `3faba35`

## 1. Umfang

Getestet wurden die REST-Schnittstellen der GamesLibrary sowie die bestehenden Backend-Funktionen. Die drei neuen MockMvc-Tests prüfen die Liste der Spiele, die Suche und eine unbekannte ID. Dabei wird der GameService gemockt, weshalb diese Tests keine echte Datenbank verwenden.

## 2. Testergebnisse

| Testklasse              |  Tests | Ergebnis         |
| ----------------------- | -----: | ---------------- |
| BackendApplicationTests |      1 | Bestanden        |
| GameApiIntegrationTest  |      4 | Bestanden        |
| GameControllerIT        |      7 | Bestanden        |
| GameControllerTest      |      3 | Bestanden        |
| GameBadgesTest          |      2 | Bestanden        |
| GameServiceTest         |      9 | Bestanden        |
| TitleNormalizerTest     |      6 | Bestanden        |
| **Total**               | **32** | **32 bestanden** |

Die drei neuen Controller-Tests lieferten die erwarteten Ergebnisse: HTTP 200 mit zwei Spielen, HTTP 200 mit dem gesuchten Spiel sowie HTTP 404 mit einer Fehlermeldung.

## 3. Offene Defekte

| ID  | Beschreibung                                           | Schweregrad |
| --- | ------------------------------------------------------ | ----------- |
| #2  | Fehlender `title`-Parameter liefert HTTP 500 statt 400 | Mittel      |

Betroffene Komponente: Fehlerbehandlung der REST-Schnittstelle.

## 4. Kennzahlen

- **Testabdeckung:** 56 % (JaCoCo, Instructions)
- **GameController-Abdeckung:** 26 %
- **Durchlaufquote:** 32 / 32 × 100 = 100 %
- **Erfolgsquote:** 32 / 32 × 100 = 100 %
- **Fehlerdichte:** 1 / 46 × 1000 ≈ 21.7 Defekte pro 1000 Codezeilen in der betroffenen Fehlerbehandlung (ohne Leerzeilen und Kommentare)

## 5. Empfehlung

Ich empfehle, die aktuelle Version noch nicht freizugeben. Zwar sind alle 32 Tests erfolgreich und die Pipeline ist grün, jedoch besteht weiterhin ein bekannter Fehler bei der Verarbeitung ungültiger Anfragen. Ausserdem liegt die Abdeckung des GameControllers erst bei 26 %, weshalb weitere Tests sinnvoll wären.
