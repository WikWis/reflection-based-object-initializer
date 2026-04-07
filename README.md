# 📦 CLI Object Reader
Prosta aplikacja w Javie do tworzenia obiektów na podstawie danych wpisywanych w konsoli (CLI).

## 🧠 Opis
Program umożliwia użytkownikowi tworzenie obiektów (np. `User`, `Administrator`) poprzez wpisywanie danych w terminalu. Wykorzystuje **refleksję (reflection)**, aby automatycznie:
* znaleźć pola klasy,
* dopasować odpowiednie settery (`setXyz`),
* przypisać wartości wpisane przez użytkownika.

## ⚙️ Jak to działa
1. Program pyta, czy chcesz dodać nowy obiekt.
2. Jeśli tak — prosi o wpisanie wartości dla każdego pola.
3. Tworzy obiekt i dodaje go do listy.
4. Na końcu wyświetla wszystkie utworzone obiekty.

## 📋 Wymagania dla klas
Aby klasa działała z `CliObjectReader`, musi:
* mieć **publiczny konstruktor bezargumentowy**
* mieć pola (fields), które będą uzupełniane
* mieć **settery przyjmujące String**

## ⚠️ Uwagi
* Wszystkie dane są wczytywane jako `String`, więc konwersja typów musi być obsłużona w setterach.
* Program nie waliduje danych wejściowych.

## 💡 Możliwe ulepszenia
* walidacja danych
* obsługa różnych typów (int, boolean itd.)
* lepszy interfejs użytkownika
* zapisywanie do pliku