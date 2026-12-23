# Assignment 2: Playlist

This project implements the core domain model for a music app using encapsulation, immutable objects, and fixed-size arrays without `ArrayList` or exceptions[cite: 1]. `Artist` is immutable, `Song` tracks play and like counts with validation, and `Playlist` manages ordered references to shared `Song` objects[cite: 1]. `Main` demonstrates normal, invalid, shared, and defensive-copy behavior, while `LabTests` verifies normal, boundary, invalid, and copy cases[cite: 1].

![UML Class Diagram](docs/classes.png)

## Compile and Run

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
