[English](README.en.md) · **Deutsch**

# Mystia's Izakaya - Lager

> Eine kleine Lagerverwaltung für Mystia's Izakaya, um Zutaten & Getränke im Blick zu behalten, entsteht als Ausbildungsprojekt.

## Funktion (V1)

Eine Desktop-Anwendung in Java (Swing) zur Bestandsverwaltung von Zutaten und Getränken. Alle Artikel stehen in einer Tabelle, Bestände werden direkt über die Oberfläche ein- und ausgelagert. Fällt ein Bestand auf oder unter seinen Mindestbestand, wird der Artikel rot markiert – ohne Popup, ohne den Arbeitsfluss zu unterbrechen.

- **Artikelübersicht** als Tabelle: Nummer, Name, Typ, Bestand, Mindestbestand
- **Ein- und Auslagern** mit frei wählbarer Menge; der Bestand fällt nie unter 0
- **Mindestbestand** pro Artikel einstellbar
- **Warnung** bei niedrigem Bestand (rote Markierung)
- **Ungültige Eingaben** werden abgelehnt und gemeldet
- **Protokoll** jeder Buchung in einer Logdatei

> In V1 leben die Daten nur im Arbeitsspeicher: Beim Start werden Demo-Werte geladen, nach dem Beenden ist alles wieder auf Anfang. Laden und Speichern per CSV folgt in V2.

Ausführliche fachliche Beschreibung: [Fachtext](docs/Fachtext.md)

## Status

```mermaid
flowchart TB
    subgraph S[" "]
        direction LR
        V1["V1 · Kern + Oberfläche"]:::done --> V2
        subgraph V2["V2 · Daten & Aufräumen"]
            A["CSV: Stamm + Bestand"]:::open
            B["Listener & Bedienung"]:::open
            C["Sortieren · Artikel pflegen"]:::open
            D["Tests · Logging"]:::open
        end
        V2 -.-> V["Vision"]:::vision
    end
    subgraph L[" "]
        direction LR
        l1["fertig"]:::done ~~~ l2["in Arbeit"]:::wip ~~~ l3["offen"]:::open ~~~ l4["Vision"]:::vision
    end
    S ~~~ L

    classDef done fill:#2e7d32,color:#fff
    classDef wip fill:#f9a825,color:#000
    classDef open fill:#e0e0e0,color:#000
    classDef vision fill:none,stroke-dasharray:5 5
    style S fill:none,stroke:none
    style L fill:none,stroke:none
```

---

## Technik

Java 25 · Maven · Swing · JUnit 5 · SLF4J + Log4j2

Fachlogik und Oberfläche sind getrennt: `StockItem` prüft jede Buchung selbst, `StockWindow` zeigt nur an und meldet Fehler.

## Starten

Voraussetzungen: Java 25, Maven

```shell
mvn package
java -jar target/IzakayaLager.jar
```

`mvn package` legt neben der `.jar` den Ordner `dependency/` an, beide gehören zusammen.

### Entwickeln

| Befehl                | Ergebnis                                                                                             |
| --------------------- | ---------------------------------------------------------------------------------------------------- |
| `mvn test`            | 14 Unit-Tests: Ein-/Auslagern, Mindestbestand, Katalogsuche - jeweils Normal-, Grenz- und Fehlerfall |
| `mvn javadoc:javadoc` | API-Doku unter `target/reports/apidocs/`                                                             |
| `mvn site`            | Projektseite mit Testbericht und Doku unter `target/site/index.html`                                 |

Jede Buchung wird in `logs/izakaya.log` protokolliert.

## Projektstruktur

```
Mystias_IzakayaLager/
├── pom.xml                        Build, Abhängigkeiten, Java-Version
├── README.md
├── README.en.md                   README (English)
├── docs/                          Fachtext (DE/EN)
└── src/
    ├── main/
    │   ├── java/rilune/izakaya/   Anwendung
    │   └── resources/log4j2.xml   Logging-Einstellungen
    └── test/java/rilune/izakaya/  Unit-Tests
```

| Klasse                                    | Aufgabe                                                    |
| ----------------------------------------- | ---------------------------------------------------------- |
| `Main`                                    | Startpunkt, lädt Demo-Werte                                |
| `StockItem`                               | Artikel mit Bestand und Mindestbestand, prüft jede Buchung |
| `StockItemType`                           | Zutat oder Getränk                                         |
| `StockItemCatalog`                        | alle Artikel (in V1 fest im Code)                          |
| `StockWindow`                             | Oberfläche: Tabelle, Buchen, Warnen                        |
| `StockItemTest`<br>`StockItemCatalogTest` | Tests zu Artikel und Katalog                               |

## Roadmap

### V2 – Daten & Aufräumen

- [ ] Artikelstamm und Bestand in zwei CSV-Dateien statt fest im Code
- [ ] Bestand nach jeder Buchung automatisch speichern
- [ ] Fehlerhafte Daten werden beim Laden gemeldet
- [ ] Listener in eigene Klassen mit gemeinsamer Basisklasse
- [ ] Tabelle nach Spalten sortierbar
- [ ] Bedienung: Eingabe markieren beim Reinklicken, Abwählen per Klick ins Leere
- [ ] Neue Artikel dem Artikelstamm hinzufügen und entfernen
- [ ] Tests und Logging für Laden & Speichern

### Danach – Richtung

Keine feste Reihenfolge: Die nächste Stufe ergibt sich aus Ausbildung und Projekt.

**Fachlich**

- Eigenschaften (z. B. süß, scharf, roh) für Artikel, mit Filter
- Einkaufspreis pro Artikel
- Rezepte: prüfen, ob die Zutaten für ein Gericht reichen _(→ Datenbank)_
- Mindestbestand automatisch aus dem Verbrauch ableiten _(→ Datenbank)_
- Kunden-Website für Vorbestellungen, Bestände werden dafür reserviert _(→ REST, Web-Frontend)_

**Technik**

- Datenbank statt CSV
- Klare Schichten nach MVC
- REST-Schnittstelle und Web-Frontend

## Hintergrund

Entsteht als Projekt in der Ausbildung zum Fachinformatiker für Anwendungsentwicklung.
Das Lager wächst Stufe für Stufe mit dem, was gerade gelernt wird.

Fan-Projekt, inspiriert vom Spiel _Touhou Mystia's Izakaya_; keine Verbindung zu den Entwicklern.

© 2026 Rilune – alle Rechte vorbehalten.
