[English](Fachtext.en.md) · **Deutsch**
# Fachtext – Mystia's Izakaya Lager
> Fachliche Beschreibung. Stand: V1, mit Blick auf V2.

## 1. Ausgangssituation
Mystia betreibt ein kleines Izakaya. Zutaten und Getränke werden laufend gesammelt, eingekauft und verbraucht. Ohne Übersicht fällt oft erst beim Kochen auf, dass etwas fehlt, oder es liegt zu viel von einer Sache herum.

## 2. Ziel und Abgrenzung
**Ziel:** Jederzeit sehen, was vorrätig ist. Ein- und Ausgänge schnell erfassen und rechtzeitig merken, wenn etwas knapp wird.

**Nicht Teil des Projekts (aktuell):** Bestellungen bei Lieferanten, Preise und Abrechnung, mehrere Standorte, Benutzerverwaltung.

## 3. Akteure
| Akteur | Rolle |
|---|---|
| Mystia (Betreiberin) | pflegt die Bestände, bucht Ein- und Ausgänge, legt Mindestbestände fest |
| Kunden *(später)* | geben Vorbestellungen über eine Website auf |

## 4. Kernprozesse
**4.1 Einlagern**
1. Artikel auswählen
2. Menge eingeben
3. System prüft: Menge größer als 0
4. Bestand wird erhöht

**4.2 Auslagern**
1. Artikel auswählen
2. Menge eingeben
3. System prüft: Menge größer als 0 und nicht größer als der Bestand
4. Bestand wird verringert

**4.3 Mindestbestand festlegen**
1. Artikel auswählen
2. Wert eingeben
3. System prüft: Wert nicht negativ
4. Mindestbestand wird gespeichert

**4.4 Bestand überwachen**
1. Nach jeder Buchung vergleicht das System Bestand und Mindestbestand
2. Liegt der Bestand auf oder unter dem Mindestbestand, wird der Artikel markiert

## 5. Fachliche Anforderungen
- Das System muss alle Artikel mit Nummer, Name, Typ, Bestand und Mindestbestand anzeigen.
- Das System muss Mengen ein- und auslagern können, ohne dass der Bestand negativ wird.
- Das System muss für jeden Artikel einen Mindestbestand führen.
- Das System muss niedrige Bestände kennzeichnen.
- Das System muss ungültige Eingaben ablehnen und melden.
- *(V2)* Das System muss die Daten dauerhaft speichern und beim Start wieder laden.

## 6. Nicht-funktionale Anforderungen
- **Bedienbarkeit:** Eine Buchung dauert nur wenige Klicks. Die Warnung bei niedrigem Bestand unterbricht nicht (kein Popup).
- **Zuverlässigkeit:** Eine abgelehnte Eingabe verändert keinen Bestand. Das ist durch Tests abgesichert.
- **Nachvollziehbarkeit:** Jede Buchung steht in einer Logdatei.
- **Wartbarkeit:** Fachlogik und Oberfläche sind getrennt.

## 7. Datenobjekte
| Objekt | Wichtige Eigenschaften | Beziehung |
|---|---|---|
| **Artikel** (Stamm) | Nummer, Name, Typ | hat genau einen Bestand |
| **Bestand** | Menge, Mindestbestand | gehört zu genau einem Artikel |
| **Artikeltyp** | Zutat oder Getränk | ein Typ hat viele Artikel |
| **Buchung** | Zeitpunkt, Artikel, Art (ein/aus/Mindestbestand), Menge | gehört zu einem Artikel; in V1 nur im Protokoll |

In V1 stecken Artikel und Bestand noch in einer Klasse. Mit V2 werden sie in Artikelstamm und Bestand getrennt.

## 8. Glossar
| Begriff | Bedeutung |
|---|---|
| Izakaya | japanische Kneipe mit kleinen Gerichten und Getränken |
| Artikelstamm | die festen Daten eines Artikels (Nummer, Name, Typ), ändern sich selten |
| Bestand | die aktuell vorrätige Menge eines Artikels |
| Mindestbestand | die Menge, ab der ein Artikel als knapp gilt |
| Buchung | jede Änderung am Bestand (Ein- oder Auslagern) oder am Mindestbestand |
