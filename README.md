# Online Store

Console app in Java — an electronics store with a cart, orders, discounts and an admin panel.

## What is this

Online Store is a project I'm building to practice Java before moving on to Spring. The task came from my mentor. It's written in plain Java, without any framework: the layers, the repositories and the dependency injection through constructors are all put together by hand, in one place (the `Shop` class).

You start the app, see a menu, and can browse products, choose a configuration (e.g. CPU, RAM and color for a laptop), add products to the cart and place an order. The admin manages the products and processes the orders. Products, users and orders are stored in JSON files, so they survive app restarts.

## App preview

**Main menu**

<img src="src/main/java/screenshot/shopMenu.png" width="250"/>

**Products**

<img src="src/main/java/screenshot/products.png" width="800"/>

**Admin panel**

<img src="src/main/java/screenshot/adminMenu.png" width="250"/>

## Features

**Customer**

- Browse all products, filter them by type (laptop, smartphone, electronic) or find one by id
- Register and log in with an email address
- Configure a product before buying — the price includes the surcharges for the chosen options
- Add products to the cart and remove them
- 10% discount for carts from 5000 PLN, visible in the cart before placing the order
- Place an order and check the status of your own orders

**Admin**

- Add, edit and remove products, change the stock
- Process all new orders at once — each one asynchronously, with an invoice issued at the end

**General**

- Input validation — wrong menu options and invalid data show a message instead of crashing the app
- Data stored in JSON files — survives app restarts (the cart is kept only while the app is running)

## Tech

Java 25, Maven, Lombok,
Layered architecture (`cli` → `service` → `repository` → `domain`) with DTOs and mappers,
Repository pattern — interfaces with JSON and in-memory implementations,
Jackson 3 for reading and writing JSON,
Collections, Streams, `Optional`, records and enums,
`CompletableFuture` and `synchronized` for processing orders and updating the stock,
`BigDecimal` for money, `Instant` and `Clock` for time (stored in UTC, shown in Polish time),
Custom unchecked exceptions,
JUnit 5, Mockito, AssertJ and ArchUnit for tests.

New discounts are easy to add: each one is a single `DiscountTier` (threshold and percent) on the list in `Shop`. If more than one matches, only the highest applies.

## How to run

**Option 1: download the app**

You only need Java 25. [Download `online-store.jar` from Releases](https://github.com/KrzysiekPorwol/Learning_Java-online_store_application/releases/latest), open a terminal in the folder with the file and run:

```bash
java -jar online-store.jar
```

It's a console app, so it has to be started from a terminal — double-clicking the file won't open a window.

**Option 2: build from source**

You need Java 25 and Maven.

```bash
git clone https://github.com/KrzysiekPorwol/Learning_Java-online_store_application.git
cd Learning_Java-online_store_application
mvn package
java -jar target/online-store.jar
```

You can also open the project in IntelliJ IDEA (it's recognized as a Maven project) and run the `Shop` class.

On the first run the app creates a `data/` folder (in the folder you started it from) with a few sample products and an admin account. There are no passwords, you log in with just an email:

- **admin:** `admin@gmail.com`
- **customer:** register your own account from the menu

To run the tests:

```bash
mvn test
```

---

# Online Store (PL)

Konsolowa aplikacja w Javie — sklep z elektroniką z koszykiem, zamówieniami, rabatami i panelem administratora.

## O co chodzi

Online Store to projekt, który rozwijam, żeby ćwiczyć Javę przed przejściem do Springa. Zadanie dostałem od mentora. Całość jest w czystej Javie, bez frameworka: warstwy, repozytoria i wstrzykiwanie zależności przez konstruktor są złożone ręcznie, w jednym miejscu (klasa `Shop`).

Uruchamiasz aplikację, widzisz menu i możesz przeglądać produkty, wybrać konfigurację (np. procesor, RAM i kolor laptopa), dodać produkty do koszyka i złożyć zamówienie. Administrator zarządza produktami i realizuje zamówienia. Produkty, użytkownicy i zamówienia są zapisywane w plikach JSON, więc przeżywają zamknięcie aplikacji.

## Prezentacja aplikacji

**Menu główne**

<img src="src/main/java/screenshot/shopMenu.png" width="250"/>

**Produkty**

<img src="src/main/java/screenshot/products.png" width="800"/>

**Panel administratora**

<img src="src/main/java/screenshot/adminMenu.png" width="250"/>

## Co robi aplikacja

**Klient**

- Przeglądanie wszystkich produktów, filtrowanie po typie (laptop, smartfon, elektronika) i wyszukiwanie po id
- Rejestracja i logowanie adresem e-mail
- Konfiguracja produktu przed zakupem — cena uwzględnia dopłaty za wybrane opcje
- Dodawanie produktów do koszyka i usuwanie ich
- Rabat 10% od 5000 zł, widoczny w koszyku jeszcze przed złożeniem zamówienia
- Składanie zamówień i podgląd statusu własnych zamówień

**Administrator**

- Dodawanie, edycja i usuwanie produktów, zmiana stanu magazynu
- Realizacja wszystkich nowych zamówień naraz — każde asynchronicznie, na końcu z wystawioną fakturą

**Ogólne**

- Walidacja danych — błędna opcja w menu czy złe dane kończą się komunikatem, a nie wywaleniem aplikacji
- Dane trzymane w plikach JSON — przeżywają zamknięcie aplikacji (koszyk istnieje tylko w trakcie jej działania)

## Technologie

Java 25, Maven, Lombok,
Architektura warstwowa (`cli` → `service` → `repository` → `domain`) z DTO i mapperami,
Wzorzec Repository — interfejsy z implementacjami JSON i w pamięci,
Jackson 3 do odczytu i zapisu JSON,
Kolekcje, strumienie, `Optional`, rekordy i enumy,
`CompletableFuture` i `synchronized` przy realizacji zamówień i zmianach stanu magazynu,
`BigDecimal` dla pieniędzy, `Instant` i `Clock` dla czasu (zapis w UTC, wyświetlanie w czasie polskim),
Własne wyjątki unchecked,
JUnit 5, Mockito, AssertJ i ArchUnit do testów.

Nowy rabat łatwo dodać: to jeden `DiscountTier` (próg i procent) na liście w klasie `Shop`. Jeśli pasuje kilka, działa tylko najwyższy.

## Uruchomienie

**Opcja 1: pobranie aplikacji**

Wystarczy Java 25. [Pobierz `online-store.jar` z zakładki Releases](https://github.com/KrzysiekPorwol/Learning_Java-online_store_application/releases/latest), otwórz terminal w folderze z plikiem i uruchom:

```bash
java -jar online-store.jar
```

To aplikacja konsolowa, więc trzeba ją uruchomić z terminala — dwuklik na pliku nie otworzy okna.

**Opcja 2: zbudowanie ze źródeł**

Potrzebujesz Javy 25 i Mavena.

```bash
git clone https://github.com/KrzysiekPorwol/Learning_Java-online_store_application.git
cd Learning_Java-online_store_application
mvn package
java -jar target/online-store.jar
```

Możesz też otworzyć projekt w IntelliJ IDEA (zostanie rozpoznany jako projekt Mavena) i uruchomić klasę `Shop`.

Przy pierwszym uruchomieniu aplikacja tworzy folder `data/` (tam, skąd ją uruchomisz) z kilkoma przykładowymi produktami i kontem administratora. Haseł nie ma, logujesz się samym adresem e-mail:

- **administrator:** `admin@gmail.com`
- **klient:** zarejestruj własne konto z menu

Uruchomienie testów:

```bash
mvn test
```
