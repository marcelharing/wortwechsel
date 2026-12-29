# Gruppenkarten

Jede Kategorie hat eine Datei:

- `WarmUpCards.kt`: Aufwärmen
- `CampfireCards.kt`: Lagerfeuer
- `SparksCards.kt`: Funkenflug
- `SharedGroupCards.kt`: gemeinsame Karten für Richtungswechsel und Weitergeben

Alle Sprachfassungen einer Karte stehen unmittelbar beieinander. Die Reihenfolge
der `Text`-Argumente ist Deutsch, Englisch, Italienisch, Französisch, Spanisch,
Niederländisch, Polnisch, Portugiesisch und Tschechisch.

Die Dateien enthalten zunächst die Fragen und danach die Spezialkarten. Manche
Gegenfragen werden anhand des deutschen Texts ihrer Ausgangsfrage zugeordnet
und direkt nach dieser eingefügt. Wird eine solche Ausgangsfrage geändert, muss
auch der Schlüssel in der zugehörigen Gegenfragen-Liste angepasst werden.
Die Zusammensetzung am Ende jeder Datei erhält die Reihenfolge der Karten.
