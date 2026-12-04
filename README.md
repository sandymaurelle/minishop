# MiniShop – Java-basiertes Kassensystem

Eine konsolenbasierte Kassensystem-Anwendung, entwickelt mit Java. Das Projekt simuliert grundlegende Abläufe eines Einzelhandelsgeschäfts – von der Produktauswahl über die Warenkorbverwaltung bis hin zur Zahlungsabwicklung.

## Projektübersicht

MiniShop ermöglicht es Benutzern, Produkte auszuwählen, Einkaufsmengen festzulegen und mehrere Käufe in einem Warenkorb zusammenzufassen. Der Gesamtbetrag wird dynamisch berechnet und kann anschließend bezahlt werden.

Nach erfolgreicher Zahlung wird der Warenkorb automatisch zurückgesetzt, sodass ein neuer Einkauf gestartet werden kann.

## Funktionen

- **Produktauswahl:** Auswahl aus vier vordefinierten Produkten mit festen Preisen.
- **Mengenverwaltung:** Eingabe der gewünschten Produktmengen.
- **Preisberechnung:** Automatische Berechnung der Einzelbeträge und Aktualisierung des Gesamtpreises.
- **Warenkorbverwaltung:** Zusammenfassung mehrerer Produkte innerhalb eines Einkaufs.
- **Preisübersicht:** Anzeige des aktuellen Gesamtbetrags.
- **Zahlungsabwicklung:** Überprüfung des eingegebenen Zahlungsbetrags.
- **Rückgeldberechnung:** Automatische Berechnung des Rückgeldes bei erfolgreicher Zahlung.
- **Transaktionsabschluss:** Zurücksetzen des Warenkorbs nach erfolgreicher Bezahlung.
- **Fehlerbehandlung:** Ausgabe entsprechender Meldungen bei ungültigen Menüauswahlen oder unzureichendem Zahlungsbetrag.

## Produktübersicht

| Produkt | Einzelpreis |
|---|---:|
| Wasser | 1,50 € |
| Brot | 2,50 € |
| Milch | 1,80 € |
| Schokolade | 3,00 € |

## Technische Umsetzung

Die Anwendung basiert auf grundlegenden Java-Konzepten:

| Bereich | Verwendete Konzepte |
|---|---|
| Benutzereingaben | `Scanner` |
| Datenverwaltung | Variablen und primitive Datentypen |
| Kontrollstrukturen | `if`, `else if`, `else` |
| Programmschleifen | `while` |
| Berechnungen | Arithmetische Operatoren |
| Transaktionslogik | Bedingte Zahlungsprüfung und Warenkorb-Reset |

Die gesamte Programmlogik ist derzeit innerhalb der `main()`-Methode implementiert. Die Anwendung kommt ohne externe Bibliotheken oder Datenbank aus.

## Programmablauf

1. Anzeige des interaktiven Produktmenüs.
2. Auswahl eines Produkts und Eingabe der gewünschten Menge.
3. Berechnung des Produktpreises und Aktualisierung des Warenkorbs.
4. Anzeige des aktuellen Gesamtbetrags.
5. Überprüfung des Warenkorbs vor der Zahlungsabwicklung.
6. Validierung des eingegebenen Zahlungsbetrags.
7. Berechnung des Rückgeldes und Abschluss der Transaktion.
8. Zurücksetzen des Warenkorbs oder Beenden der Anwendung.

## Technologien & Entwicklungsumgebung

- **Programmiersprache:** Java
- **IDE:** IntelliJ IDEA
- **Versionsverwaltung:** Git
- **Code-Repository:** GitHub

## Projektziel

Ziel dieses Projekts ist die praktische Anwendung grundlegender Programmierkonzepte anhand eines realitätsnahen Anwendungsfalls.

Der Schwerpunkt liegt auf der Entwicklung einer funktionierenden Geschäftslogik, der Verarbeitung von Benutzereingaben sowie der Umsetzung einfacher Einkaufs- und Zahlungsprozesse.

---

**Projektstatus:** Abgeschlossen
