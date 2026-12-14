# Stock Management System (Java)

A command-line stock manager for a small shop, written in Java. You can sell
products, take in deliveries, add new products, see stock reports and a
reorder list, and look back through a history of every sale and delivery.
Stock and history are stored in a SQLite database, so everything is kept
between runs.

This is a Java rewrite of my Python project,
[stock_system_oop](https://github.com/RSmithCoding/stock_system_oop), built
in stages to learn Java, then databases, then Spring Boot and REST APIs.

> **This repository is complete.** It covers phases 1 and 2: a console app
> backed by a SQLite database. The project continues as a Spring Boot REST API
> in **[stock-api](https://github.com/RSmithCoding/stock-api)**.

## Project roadmap

- [x] **Phase 1: Java console app.** Rewrite the Python version in plain Java, with the same features and design.
- [x] **Phase 2: Database.** Replace in-memory storage with a SQLite database using JDBC, so stock and history are saved between runs.
- [ ] **Phase 3: Spring Boot REST API.** Continued in [stock-api](https://github.com/RSmithCoding/stock-api): the console menu becomes API endpoints for products, sales, deliveries and history.
- [ ] **Phase 4: Polish.** Validation, tests with JUnit and a production database, also in [stock-api](https://github.com/RSmithCoding/stock-api).

## Features

- **Sell** products. A sale is refused if there isn't enough stock, and you
  get a warning when a product drops to its reorder level.
- **Receive** deliveries to top up stock.
- **Add** new products with a name, price, starting quantity and reorder
  level. Duplicate product names are refused.
- **Report** every product's price, quantity, reorder level and stock value,
  plus the total value of all stock.
- **Reorder list** showing only the products at or below their reorder level.
- **History** of every sale and delivery with its date and time. View all of
  it, or only sales or only deliveries, with a grand total.
- **Saved in a database.** Stock and history are stored in SQLite, and the
  database and its tables are created automatically on the first run, with
  three starter products.
- **Input checking.** Every prompt keeps asking until it gets a valid answer:
  no blank names, no words where numbers are needed, and no zero or negative
  amounts.
- **Error handling.** A database error shows a message and returns you to
  the menu instead of crashing the program.

## Getting started

You need a JDK (Java 17 or newer) and IntelliJ IDEA.

1. Clone the repository and open it in IntelliJ.
2. The project uses the SQLite JDBC driver (`org.xerial:sqlite-jdbc`). It's
   listed in the IntelliJ project settings, so IntelliJ should download it
   automatically. If not, add it through **File → Project Structure →
   Libraries → + → From Maven…**.
3. Open `src/com/rsmithcoding/stock/Main.java` and click the green ▶ next to `main`.

The first run creates `stock.db` in the project folder. Delete that file to
start again with the default stock.

On Java 24 and newer, you may see warnings about a "restricted method" when
SQLite loads. They're harmless. To hide them, add this to the run
configuration's VM options:

```
--enable-native-access=ALL-UNNAMED
```

Then type a command at the prompt:
`sell`, `receive`, `add`, `report`, `reorder`, `history` or `quit`.

## Project structure

```
stock-system-java/
└── src/com/rsmithcoding/stock/
    ├── Main.java                # Menu loop and user input
    ├── Stock.java               # Stock rules: sell, receive, add, report, reorder
    ├── History.java             # History rules: record and print with totals
    ├── Product.java             # One product
    ├── HistoryItem.java         # One sale or delivery
    ├── ProductRepository.java   # SQL for the product table
    ├── HistoryRepository.java   # SQL for the history table
    └── Database.java            # Connection, table creation and starter data
```

### How it's designed

The program is split into layers, and each class has one job:

```
Main  ──▶  Stock    ──▶  ProductRepository  ──▶  SQLite database
      ──▶  History  ──▶  HistoryRepository  ──▶  (via Database)
```

- **`Main`** collects and checks input and calls `Stock` and `History`. It
  contains no stock logic and no SQL.
- **`Stock` and `History`** hold the business rules: whether a sale can go
  ahead, what counts as low stock, how history is filtered and totalled.
- **The repositories** only run SQL. They turn database rows into
  `Product` and `HistoryItem` objects, and save changes back.
- **`Database`** opens connections, creates the tables if they don't exist,
  and adds the starter products if the product table is empty.
- **`Product` and `HistoryItem`** hold their own data and rules, and know
  nothing about the database.

This layout matches how a Spring Boot application is structured, and phase 3
reuses it in [stock-api](https://github.com/RSmithCoding/stock-api): `Main`
becomes a controller, `Stock` and `History` become services, the repositories
become Spring Data repositories, and the hand-written JDBC is replaced by JPA.

**`Product`**

| Method | What it does |
|---|---|
| `addStock(amount)` / `downStock(amount)` | Increase or decrease the quantity |
| `checkStock(amount)` | Returns `true` if there's enough for a sale |
| `levelIsLow()` | Returns `true` if at or below the reorder level |
| `stockValue()` | Returns price × quantity |
| `toString()` | Formats the product's line in the stock report |
| `getName()`, `getPrice()`, `getQuantity()`, `getReorder()` | Read-only access to its details |

**`Stock`**

| Method | What it does |
|---|---|
| `checkProduct(name)` | Returns the `Product`, or `null` with a message if it isn't stocked |
| `sellProduct(name, quantity)` | Checks stock, reduces it and saves; returns the product, or `null` if refused |
| `receiveProduct(name, quantity)` | Adds stock and saves; returns the product, or `null` if not found |
| `addNewProduct(name, price, quantity, reorder)` | Adds a new product unless the name already exists |
| `report()` | Prints every product and the total stock value |
| `reorderLevel()` | Prints only the products that need reordering |

**`ProductRepository`**

| Method | SQL |
|---|---|
| `findByName(name)` | `SELECT ... WHERE name = ?` |
| `findAll()` | `SELECT * FROM product` |
| `addProduct(product)` | `INSERT INTO product ...` |
| `updateQuantity(product)` | `UPDATE product SET quantity = ? WHERE name = ?` |

**`HistoryItem`** is one sale or delivery. New entries are stamped with the
current date and time; entries loaded from the database keep their saved date.

**`History`** records new entries and prints them, all or filtered by
`sale` or `delivery`, with a grand total.

**`HistoryRepository`**

| Method | SQL |
|---|---|
| `findAll()` | `SELECT * FROM history` |
| `addHistoryItem(item)` | `INSERT INTO history ...` |

## What I learned

### Phase 1: moving from Python to Java

- **Static typing:** every variable, field and parameter declares its type,
  and the compiler catches type mistakes before the program runs
- **Access modifiers:** `private` fields with getter methods, so other classes
  have to ask an object for its data instead of changing it directly
- **Collections:** `HashMap` in place of Python dictionaries and `ArrayList`
  in place of lists, with generics like `Map<String, Product>`
- **One public class per file**, organised into a package
- **Constructors and `this`** in place of `__init__` and `self`, and
  **constructor overloading** in place of default parameters
- **`toString()` with `@Override`** in place of `__str__`
- **`static`**: what belongs to the class rather than to an object
- **Comparing strings with `.equals()`** instead of `==`
- **Reading input with `Scanner.nextLine()`** and converting it with
  `Integer.parseInt` and `Double.parseDouble`, catching `NumberFormatException`
- **Switch expressions** with `->` for the menu

### Phase 2: databases with JDBC

- Adding a library (the SQLite JDBC driver) to a Java project
- Opening connections, and closing them automatically with **try-with-resources**
- **`PreparedStatement`** with `?` placeholders for safe SQL
- **`executeQuery()`** for `SELECT` and reading rows from a `ResultSet`,
  and **`executeUpdate()`** for `INSERT` and `UPDATE`
- The **repository pattern**: keeping SQL in its own classes, separate from
  business rules and from user input
- Why changes to an object loaded from a database have to be **saved back**
- Storing dates as text and converting with `toString()` and `LocalDateTime.parse()`
- Handling `SQLException` in one place so errors don't end the program
- **Git:** working on a feature branch, merging into `main`, and using
  `.gitignore` to keep the database file out of the repository

## What's next

Phase 3 continues in **[stock-api](https://github.com/RSmithCoding/stock-api)**,
where this design becomes a Spring Boot REST API: the same products, stock
rules and history, served as JSON endpoints, with proper HTTP error responses
and transactions.
