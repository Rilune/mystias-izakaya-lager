[Deutsch](README.md) · **English** *(translated with Claude)*

# Mystia's Izakaya - Inventory

> A small inventory management tool that keeps track of the ingredients & drinks at Mystia's Izakaya, built as a training project.

## Features (V1)

A desktop application in Java (Swing) for managing the stock of ingredients and drinks. All items are listed in a table, and stock is added or removed directly through the interface. If an item's stock drops to or below its minimum stock, the item is highlighted in red – no popup, no interruption of the workflow.

- **Item overview** as a table: number, name, type, stock, minimum stock
- **Add and remove stock** in any quantity; stock never drops below 0
- **Minimum stock** adjustable per item
- **Warning** on low stock (red highlight)
- **Invalid input** is rejected and reported
- **Log** of every transaction in a log file

> In V1 all data lives in memory only: demo values are loaded at startup, and everything resets after closing. Loading and saving via CSV follows in V2.

Detailed business description: [Functional specification](docs/Fachtext.en.md)

## Status

```mermaid
flowchart TB
    subgraph S[" "]
        direction LR
        V1["V1 · Core + UI"]:::done --> V2
        subgraph V2["V2 · Data & Cleanup"]
            A["CSV: master data + stock"]:::open
            B["Listeners & usability"]:::open
            C["Sorting · managing items"]:::open
            D["Tests · logging"]:::open
        end
        V2 -.-> V["Vision"]:::vision
    end
    subgraph L[" "]
        direction LR
        l1["done"]:::done ~~~ l2["in progress"]:::wip ~~~ l3["open"]:::open ~~~ l4["vision"]:::vision
    end
    S ~~~ L

    classDef done fill:#2e7d32,color:#fff
    classDef wip fill:#f9a825,color:#000
    classDef open fill:#e0e0e0,color:#000
    classDef vision fill:none,stroke-dasharray:5 5
    style S fill:none,stroke:none
    style L fill:none,stroke:none
```

---

## Tech

Java 25 · Maven · Swing · JUnit 5 · SLF4J + Log4j2

Business logic and UI are separated: `StockItem` validates every transaction itself, `StockWindow` only displays and reports errors.

## Getting started

Requirements: Java 25, Maven

```shell
mvn package
java -jar target/IzakayaLager.jar
```

`mvn package` creates the `dependency/` folder next to the `.jar`; both belong together.

### Development

| Command               | Result                                                                                                      |
| --------------------- | ----------------------------------------------------------------------------------------------------------- |
| `mvn test`            | 14 unit tests: adding/removing stock, minimum stock, catalog lookup – each with normal, edge and error case |
| `mvn javadoc:javadoc` | API docs in `target/reports/apidocs/`                                                                       |
| `mvn site`            | Project site with test report and docs in `target/site/index.html`                                          |

Every transaction is logged to `logs/izakaya.log`.

## Project structure

```
Mystias_IzakayaLager/
├── pom.xml                        build, dependencies, Java version
├── README.md                      README (German)
├── README.en.md
├── docs/                          functional specification (DE/EN)
└── src/
    ├── main/
    │   ├── java/rilune/izakaya/   application
    │   └── resources/log4j2.xml   logging configuration
    └── test/java/rilune/izakaya/  unit tests
```

| Class                                     | Purpose                                                        |
| ----------------------------------------- | -------------------------------------------------------------- |
| `Main`                                    | entry point, loads demo values                                 |
| `StockItem`                               | item with stock and minimum stock, validates every transaction |
| `StockItemType`                           | ingredient or drink                                            |
| `StockItemCatalog`                        | all items (hard-coded in V1)                                   |
| `StockWindow`                             | UI: table, transactions, warning                               |
| `StockItemTest`<br>`StockItemCatalogTest` | tests for items and catalog                                    |

## Roadmap

### V2 – Data & Cleanup

- [ ] Item master data and stock in two CSV files instead of hard-coded
- [ ] Stock is saved automatically after every transaction
- [ ] Invalid data is reported when loading
- [ ] Listeners in their own classes with a shared base class
- [ ] Table sortable by column
- [ ] Usability: input is selected on click, deselect by clicking empty space
- [ ] Add and remove items in the master data
- [ ] Tests and logging for loading & saving

### Beyond – Direction

No fixed order: the next stage follows from training and project.

**Business**

- Properties (e.g. sweet, spicy, raw) for items, with filter
- Purchase price per item
- Recipes: check whether the ingredients suffice for a dish _(→ database)_
- Derive minimum stock automatically from consumption _(→ database)_
- Customer website for pre-orders, reserving stock for them _(→ REST, web frontend)_

**Tech**

- Database instead of CSV
- Clear layers following MVC
- REST interface and web frontend

## Background

Built as a project during vocational training as an IT specialist for application development (Fachinformatiker für Anwendungsentwicklung).
The inventory grows step by step with what is currently being learned.

Fan project, inspired by the game _Touhou Mystia's Izakaya_; not affiliated with its developers.

© 2026 Rilune – all rights reserved.
