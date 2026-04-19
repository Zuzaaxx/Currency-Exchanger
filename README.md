# Lab1 - Currency Exchanger

Prosta aplikacja konsolowa w Java do przeliczania walut na podstawie kursow NBP (tabela A).

## Co robi program
- Pobiera dane XML z API NBP.
- Parsuje liste walut i kursow srednich.
- Pozwala podac walute zrodlowa, docelowa oraz kwote.
- Oblicza wynik wymiany wedlug wzoru `(amount * rateFrom) / rateTo`.

## Uruchomienie (Windows, PowerShell)
W katalogu projektu:

```powershell
javac -d out src\*.java
java -cp out Main
```

## Struktura (skrot)
- `Main` - logika aplikacji i interakcja z uzytkownikiem.
- `DataConnectionProvider` - pobieranie XML z API.
- `NodeListProvider` + `CollectionProvider` - parsowanie XML do obiektow `Currency`.
- `CurrencyList` - kolekcja walut i wyszukiwanie po kodzie.
- `Exchanger` - przeliczanie kwoty.
