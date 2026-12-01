# Einkaufsapp – Infosheet

## Was macht die App?

Die Einkaufsapp ist ein Java-Konsolenshop. Sie zeigt Produkte an, nimmt Produktauswahl und Menge entgegen, berechnet die Einzelpreise und speichert die Gesamtsumme bis zum Ende des Einkaufs.

## Funktionen

- Sechs Produkte auswählen: Apfel, Brot, Milch, Käse, Nudeln und Saft.
- Menge für ein ausgewähltes Produkt eingeben.
- Preis des aktuellen Einkaufs und bisherige Gesamtsumme anzeigen.
- Saft korrekt inklusive 0,50 Euro Pfand pro Stück berechnen.
- Ungültige Produktnummern und Mengen kleiner oder gleich `0` ablehnen.
- Einkauf mit `0` beenden.
- Einkaufsbon mit Zwischensumme und Endbetrag anzeigen.

## Start in IntelliJ IDEA

1. Projektordner `agentic-codingv2` öffnen.
2. `src/Main.java` öffnen.
3. Auf das grüne Dreieck neben der `main`-Methode klicken.
4. `Run 'Main.main()'` auswählen.
5. Die Eingaben im Run-Fenster eingeben und jeweils mit Enter bestätigen.

## Bedienung

| Eingabe | Bedeutung |
|---|---|
| `1` | Apfel – 1,00 Euro |
| `2` | Brot – 3,00 Euro |
| `3` | Milch – 2,00 Euro |
| `4` | Käse – 2,50 Euro |
| `5` | Nudeln – 2,00 Euro |
| `6` | Saft – 1,20 Euro + 0,50 Euro Pfand |
| `0` | Einkauf beenden |

## Beispiel für eine Demonstration

1. Eingabe `5` zeigen: Die App lehnt die unbekannte Auswahl ab.
2. Eingabe `4`, dann Menge `2`: Zwei Käse kosten 5,00 Euro.
3. Eingabe `6`, dann Menge `2`: Zwei Säfte kosten inklusive Pfand 3,40 Euro.
4. Eingabe `0`: Der Einkaufsbon zeigt 8,40 Euro an.
