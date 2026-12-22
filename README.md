# Java Inventory Management

An in-memory inventory with validated item creation, stock updates, and low-stock filtering.

## Objective
Practice encapsulation, maps, and inventory invariants.

## Technologies Used
Java 17+ standard library.

## Requirements
JDK 17+.

## Working Principle
Each item has a unique ID, nonblank name, and nonnegative quantity. Adjustments must leave quantity nonnegative.

## Implementation
`src/Inventory.java` implements item state and stock adjustments; tests exercise constraints.

## Execution Instructions
`javac -d out src/*.java tests/SmokeTest.java && java -ea -cp out SmokeTest`.

## Circuit Diagram
Not applicable: software application.

## Results and Output
Test entries are synthetic; no real inventory is represented.

## Applications
Inventory management fundamentals and Java collection practice.

## Future Improvements
Add persistence, quantities by location, and audit history.
