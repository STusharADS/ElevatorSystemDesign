# Elevator System Design

This repository contains the class diagram and implementation for an elevator system assignment.

## Repository Content

- `class-diagram.mmd`
- `src/main/java/com/elevator/...`

## Features

- Elevator Controller with request scheduling
- Internal and external request handling
- Elevator movement simulation with `step()`
- Panel and button handling per elevator
- Door and display support
- Up and down stop management using `TreeSet`

## Run

```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.elevator.Main"
```

If `exec:java` is not available, run:

```bash
mvn package
java -cp target/classes com.elevator.Main
```

## Class Diagram

Open `class-diagram.mmd` in VS Code Mermaid preview or any Mermaid-compatible viewer.
