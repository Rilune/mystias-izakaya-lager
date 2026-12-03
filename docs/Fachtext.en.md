[Deutsch](Fachtext.md) · **English** *(translated with Claude)*
# Functional Specification – Mystia's Izakaya Inventory
> Business description. Status: V1, looking ahead to V2.

## 1. Initial situation
Mystia runs a small izakaya. Ingredients and drinks are constantly gathered, bought and used up. Without an overview, it often only becomes clear while cooking that something is missing, or there is too much of one thing lying around.

## 2. Goal and scope
**Goal:** See at any time what is in stock. Record incoming and outgoing goods quickly and notice early when something is running low.

**Not part of the project (currently):** Orders from suppliers, prices and billing, multiple locations, user management.

## 3. Actors
| Actor | Role |
|---|---|
| Mystia (owner) | maintains the stock, records incoming and outgoing goods, sets minimum stock |
| Customers *(later)* | place pre-orders via a website |

## 4. Core processes
**4.1 Adding stock**
1. Select item
2. Enter quantity
3. System checks: quantity greater than 0
4. Stock is increased

**4.2 Removing stock**
1. Select item
2. Enter quantity
3. System checks: quantity greater than 0 and not greater than the stock
4. Stock is decreased

**4.3 Setting minimum stock**
1. Select item
2. Enter value
3. System checks: value not negative
4. Minimum stock is saved

**4.4 Monitoring stock**
1. After every transaction the system compares stock and minimum stock
2. If the stock is at or below the minimum stock, the item is highlighted

## 5. Functional requirements
- The system must display all items with number, name, type, stock and minimum stock.
- The system must be able to add and remove quantities without the stock becoming negative.
- The system must keep a minimum stock for every item.
- The system must mark low stock.
- The system must reject and report invalid input.
- *(V2)* The system must store data persistently and load it again at startup.

## 6. Non-functional requirements
- **Usability:** A transaction takes only a few clicks. The low-stock warning does not interrupt (no popup).
- **Reliability:** A rejected input does not change any stock. This is covered by tests.
- **Traceability:** Every transaction is recorded in a log file.
- **Maintainability:** Business logic and UI are separated.

## 7. Data objects
| Object | Key properties | Relationship |
|---|---|---|
| **Item** (master data) | number, name, type | has exactly one stock |
| **Stock** | quantity, minimum stock | belongs to exactly one item |
| **Item type** | ingredient or drink | one type has many items |
| **Transaction** | time, item, kind (in/out/minimum stock), quantity | belongs to one item; in V1 only in the log |

In V1, item and stock are still combined in one class. V2 splits them into item master data and stock.

## 8. Glossary
| Term | Meaning |
|---|---|
| Izakaya | Japanese pub serving small dishes and drinks |
| Item master data | the fixed data of an item (number, name, type), rarely changes |
| Stock | the quantity of an item currently available |
| Minimum stock | the quantity at which an item counts as running low |
| Transaction | any change to the stock (adding or removing) or to the minimum stock |
