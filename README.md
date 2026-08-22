# Structural Design Patterns in Java

This project implements and demonstrates all seven Gang of Four structural
design patterns using small, independent Java examples.

**Author:** Randa Al-Jumaili  
**Java:** 17  
**Build tool:** Maven (no external dependencies)

## Purpose

Structural patterns describe how classes and objects can be composed into
larger, flexible structures. Their goal is to reduce coupling so that a change
inside one component does not force changes throughout the complete system.

## Implemented patterns

| Pattern | Example in this project | Structural idea demonstrated |
|---|---|---|
| Adapter | Fahrenheit sensor to Celsius service | Converts an incompatible interface into the interface the client expects. |
| Bridge | Alerts and delivery channels | Separates an abstraction from its implementation so both can change independently. |
| Composite | Files and folders | Represents a tree and treats individual and composite objects uniformly. |
| Decorator | Coffee and optional ingredients | Adds responsibilities by wrapping an object instead of changing its class. |
| Facade | Travel booking | Gives the client one simple entry point to several complex subsystems. |
| Flyweight | Trees in a forest | Shares repeated intrinsic state between many objects to reduce memory usage. |
| Proxy | Confidential document | Uses a substitute object to add access control, auditing, and lazy loading. |

## Project structure

```text
structural-design-patterns-java/
├── pom.xml
├── README.md
├── DEMO_OUTPUT.txt
└── src/main/java/com/randa/structuralpatterns/
    ├── Main.java
    ├── adapter/AdapterDemo.java
    ├── bridge/BridgeDemo.java
    ├── composite/CompositeDemo.java
    ├── decorator/DecoratorDemo.java
    ├── facade/FacadeDemo.java
    ├── flyweight/FlyweightDemo.java
    └── proxy/ProxyDemo.java
```

## How to run in IntelliJ IDEA

1. Open IntelliJ IDEA and select **Open**.
2. Select the `structural-design-patterns-java` folder.
3. If IntelliJ asks, choose **Load Maven Project**.
4. Make sure **Project SDK 17** (or newer) is selected.
5. Open `src/main/java/com/randa/structuralpatterns/Main.java`.
6. Click the green run button next to `main`, then choose **Run 'Main.main()'**.

The console will show a separate demonstration for every pattern.
The verified console result is also included in `DEMO_OUTPUT.txt`.

## How to run from a terminal

With Maven and JDK 17 installed:

```bash
mvn clean package
java -cp target/classes com.randa.structuralpatterns.Main
```

Without Maven:

```bash
mkdir -p out
javac -d out $(find src/main/java -name "*.java")
java -cp out com.randa.structuralpatterns.Main
```

## What the output proves

- **Adapter:** `77.0 F` is supplied to a Celsius-only client as `25.0 C`.
- **Bridge:** two alert types work with two delivery channels without creating
  a separate class for every possible combination.
- **Composite:** the same `sizeInKb()` operation works for a single file and a
  complete folder tree.
- **Decorator:** milk and caramel change one coffee object's description and
  price at runtime.
- **Facade:** the client books a flight, hotel, and payment through one method.
- **Flyweight:** four tree contexts reuse only two shared `TreeType` objects.
- **Proxy:** unauthorized access is denied and the real document is loaded only
  after an authorized request.

## Design notes

Each example contains the standard participants of its pattern and prints a
clear result. The examples are intentionally small so the object composition is
easy to explain during an assignment demonstration. The code uses only the Java
standard library and was written specifically for this project.

## Reference

The assignment's reference repository was used to confirm the structural
pattern list:

- https://github.com/DianaScurtu/design_patterns/tree/main/structural_design_patterns
