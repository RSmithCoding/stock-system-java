# Stock Management System (Java)

A command-line stock manager for a small shop, written in Java. You can sell
products, take in deliveries, add new products, see stock reports and a
reorder list, and look back through a history of every sale and delivery.

This is a Java rewrite of my Python project,
[stock_system_oop](https://github.com/RSmithCoding/stock_system_oop). I'm
rebuilding it in stages to learn Java, then databases, then Spring Boot and
REST APIs.

## Project roadmap

- [x] **Phase 1: Java console app.** Rewrite the Python version in plain Java, with the same features and design.
- [ ] **Phase 2: Database.** Replace in-memory storage with a database, so stock and history are saved between runs.
- [ ] **Phase 3: Spring Boot REST API.** Replace the console menu with API endpoints for products, sales, deliveries and history.
- [ ] **Phase 4: Polish.** Validation, error responses and unit tests with JUnit.

## Features (phase 1)

- **Sell** products. A sale is refused if there isn't enough stock, and you
  get a warning when a product drops to its reorder level.
- **Receive** deliveries to top up stock.
- **Add** new products with a name, price, starting quantity and reorder level.
- **Report** every product's price, quantity, reorder level and stock value,
  plus the total value of all stock.
- **Reorder list** showing only the products at or below their reorder level.
- **History** of every sale and delivery with its date and time. View all of
  it, or only sales or only deliveries, with a grand total.
- **Input checking.** Every prompt keeps asking until it gets a valid answer:
  no blank names, no words where numbers are needed, and no zero or negative
  amounts.

Data is held in memory in this phase, so it resets each time the program
starts. Saving is coming in phase 2.

## Getting started

You need a JDK (Java 17 or newer).

1. Clone the repository and open it in IntelliJ IDEA.
2. Open `src/com/rsmithcoding/stock/Main.java`.
3. Click the green ▶ next to `main`.

Then type a command at the prompt:
`sell`, `receive`, `add`, `report`, `reorder`, `history` or `quit`.

## Project structure

```
stock-system-java/
└── src/com/rsmithcoding/stock/
    ├── Main.java          # Menu loop and user input
    ├── Product.java       # One product
    ├── Stock.java         # All products
    ├── HistoryItem.java   # One sale or delivery
    └── History.java       # All history entries
```

### How it's designed

Each class has one job.

**`Product`** stores its own name, price, quantity and reorder level. All
fields are `private`, and other classes use its methods instead:

| Method | What it does |
|---|---|
| `addStock(amount)` / `downStock(amount)` | Increase or decrease the quantity |
| `checkStock(amount)` | Returns `true` if there's enough for a sale |
| `levelIsLow()` | Returns `true` if at or below the reorder level |
| `stockValue()` | Returns price × quantity |
| `toString()` | Formats the product's line in the stock report |
| `getName()`, `getPrice()`, `getQuantity()`, `getReorder()` | Read-only access to its details |

**`Stock`** keeps every product in a `Map<String, Product>`, keyed by name:

| Method | What it does |
|---|---|
| `checkProduct(name)` | Returns the `Product`, or `null` if it isn't stocked |
| `addNewProduct(name, price, quantity, reorder)` | Creates and stores a new product |
| `report()` | Prints every product and the total stock value |
| `reorderLevel()` | Prints only the products that need reordering |

**`HistoryItem`** is one sale or delivery. It records the date and time
automatically when it's created.

| Method | What it does |
|---|---|
| `lineTotal()` | Returns price × quantity for this entry |
| `toString()` | Formats the entry as one line, including the date |
| `getStatus()` | Returns `"sale"` or `"delivery"` |

**`History`** keeps every entry in a `List<HistoryItem>`:

| Method | What it does |
|---|---|
| `addHistory(status, name, price, quantity)` | Records a new entry |
| `printHistory(status)` | Prints all entries, or only sales or deliveries, with a total |
| `grandTotal(status)` | Returns the total value of the matching entries |

**`Main`** runs the menu with a `switch` and uses helper methods (`getName`,
`getPrice`, `getValue` and `getStatus`) to collect valid input with a single
shared `Scanner`. It contains no stock logic of its own.

## What I learned moving from Python to Java

- **Static typing:** every variable, field and parameter declares its type,
  and the compiler catches type mistakes before the program runs
- **Access modifiers:** `private` fields with getter methods, so other classes
  have to ask an object for its data instead of changing it directly
- **Collections:** `HashMap` in place of Python dictionaries and `ArrayList`
  in place of lists, with generics like `Map<String, Product>`
- **One public class per file**, organised into a package
- **Constructors and `this`** in place of `__init__` and `self`
- **`toString()` with `@Override`** in place of `__str__`
- **`static`**: what belongs to the class rather than to an object, and why
  `main` and its helpers are static
- **Comparing strings with `.equals()`** instead of `==`
- **Reading input with `Scanner.nextLine()`** and converting it with
  `Integer.parseInt` and `Double.parseDouble`, catching `NumberFormatException`
- **Switch expressions** with `->` for the menu
- **Formatting output** with `.formatted()`, column widths and `DateTimeFormatter`
- **Git in IntelliJ:** committing and pushing, and fixing a diverged branch
  after amending a commit that had already been pushed
