# Android Device Registry

Aplikacja mobilna na platformę Android realizująca funkcjonalność katalogu urządzeń (producent, model, wersja systemu, strona WWW). Architektura projektu oparta jest na oficjalnym wzorcu rekomendowanym przez Google (Android Architecture Components: MVVM + Room + LiveData).

---

## Spis treści
1. [Funkcjonalności](#funkcjonalności)
2. [Architektura i technologie](#architektura-i-technologie)
3. [Struktura modułów](#struktura-modułów)
4. [Baza danych i model danych](#baza-danych-i-model-danych)
5. [Instalacja i uruchomienie](#instalacja-i-uruchomienie)
6. [Instrukcja użytkowania](#instrukcja-użytkowania)
7. [Aktualny stan implementacji i ograniczenia](#aktualny-stan-implementacji-i-ograniczenia)

---

## Funkcjonalności

### 1. Zarządzanie bazą urządzeń (CRUD)
* **Prezentacja listy**: Odczyt i wyświetlanie listy urządzeń z bazy danych w komponencie `RecyclerView`.
* **Reaktywność (LiveData)**: Automatyczne odświeżanie interfejsu użytkownika w czasie rzeczywistym przy każdej modyfikacji bazy danych.
* **Dodawanie elementu (`AddElementActivity`)**:
  * Formularz z polami: producent (*Manufacturer*), model (*Model*), wersja Androida (*Android Version*), strona internetowa (*WWW*).
  * Walidacja formularza przed zapisem – blokada zapisu przy pustych polach (`setError`).
* **Edycja elementu**: Kliknięcie dowolnej pozycji na liście otwiera formularz edycyjny wypełniony danymi wybranego rekordu.
* **Usuwanie gestem (Swipe-to-delete)**: Szybkie usuwanie pojedynczego rekordu poprzez przeciągnięcie wiersza w lewo lub w prawo (`ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT`).
* **Czyszczenie bazy**: Przycisk umożliwiający usunięcie wszystkich wpisów z bazy danych za jednym razem (`deleteAll`).

### 2. Integracje zewnętrzne
* **Podgląd strony WWW**: Przycisk na ekranie edycji/dodawania uruchamia zewnętrzną przeglądarkę internetową za pośrednictwem niejawnej intencji (`Intent.ACTION_VIEW`), automatycznie uzupełniając brakujący prefiks protokołu (`http://`).

---

## Architektura i technologie

Aplikacja została zaprojektowana zgodnie z warstwową architekturą **MVVM (Model-View-ViewModel)**:

* **Język**: Java
* **Baza danych**: SQLite zarządzana przez bibliotekę **Room Persistence Library**.
* **Zarządzanie stanem i reaktywność**:
  * `AndroidViewModel` / `ViewModelProvider`: Separacja logiki biznesowej od cyklu życia Aktywności.
  * `LiveData`: Reaktywny przepływ danych z DAO bezpośrednio do warstwy UI.
  * `Repository Pattern`: Pośrednik izolujący źródła danych od ViewModelu.
  * Pula wątków (`Executors.newFixedThreadPool(4)`): Asynchroniczne wykonywanie operacji zapisu, aktualizacji i kasowania poza głównym wątkiem UI.
* **UI & Material Design**:
  * `RecyclerView` + `Adapter` + `ViewHolder`
  * `FloatingActionButton` (FAB)
  * `ItemTouchHelper`

---

## Struktura modułów

```text
com.example.projekt2/
├── MainActivity.java        # Główny ekran, lista RecyclerView, gesty przeciągania, obsługa menu akcji
├── AddElementActivity.java  # Ekran formularza dodawania/edycji z walidacją i uruchamianiem przeglądarki
├── Element.java             # Encja Room (@Entity) reprezentująca tabelę 'element_table'
├── ElementDao.java          # Interfejs DAO definiujący zapytania SQL i metody CRUD
├── ElementRepository.java   # Warstwa repozytorium asynchronicznie delegująca zadania do bazy danych
├── ElementRoomDatabase.java # Singleton bazy Room, konfiguracja puli wątków i dane początkowe (callback)
├── ElementViewModel.java    # ViewModel dostarczający LiveData do MainActivity
└── ElementListAdapter.java  # Adapter listy z obsługą zdarzeń kliknięcia
```

---

## Baza danych i model danych

Encja `Element` odwzorowuje tabelę `element_table`:

| Pole | Typ | Adnotacja / Rola |
| :--- | :--- | :--- |
| `id` | `int` | `@PrimaryKey(autoGenerate = true)` |
| `manufacturer` | `String` | Nazwa producenta urządzenia |
| `model` | `String` | Nazwa modelu urządzenia |
| `androidVersion` | `String` | Wersja systemu operacyjnego |
| `www` | `String` | Adres URL powiązany z urządzeniem |

Baza danych przy pierwszym utworzeniu automatycznie zasila się dwoma rekordami początkowymi (wewnątrz `RoomDatabase.Callback.onCreate`).

---

## Instalacja i uruchomienie

1. Sklonuj repozytorium:
   ```bash
   git clone https://github.com/TomaszMarek/Android-DeviceManager
   ```
2. Otwórz projekt w środowisku **Android Studio**.
3. Zsynchronizuj projekt z plikami Gradle (`Sync Project with Gradle Files`).
4. Uruchom aplikację na emulatorze lub fizycznym urządzeniu z systemem Android:
   * Skrót klawiszowy: `Shift + F10`.

---

## Instrukcja użytkowania

1. **Dodawanie nowego urządzenia**:
   * Kliknij okrągły przycisk akcji (**FAB**) w prawym dolnym rogu ekranu głównego.
   * Wypełnij wszystkie pola formularza i naciśnij **Zapisz**.
2. **Edycja urządzenia**:
   * Dotknij wybranego wiersza na liście.
   * Zmodyfikuj dane w formularzu i zatwierdź przyciskiem **Zapisz**.
3. **Usunięcie urządzenia**:
   * Przeciągnij palcem wiersz urządzenia w lewo lub w prawo.
4. **Czyszczenie listy**:
   * Kliknij przycisk **Usuń wszystkie** na ekranie głównym.
5. **Otwieranie strony WWW**:
   * Będąc w widoku formularza, kliknij przycisk **WWW** – aplikacja otworzy stronę w domyślnej przeglądarce urządzenia.
