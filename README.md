# Assignment 1

OOP Java assignment (AITU). Reads points from `src/source.txt`, builds a shape, and prints the perimeter, longest side, and average side.

## Files
- `src/MyApplication.java` - reads the file and runs the program
- `src/models/Point.java` - stores x/y coordinates and calculates distance
- `src/models/Shape.java` - stores the list of points and calculates perimeter, longest side, and average side
- `src/source.txt` - input coordinates

## How to run
Works in any Java IDE (IntelliJ IDEA, Eclipse, NetBeans) or from the terminal with a JDK installed.

Terminal example from the project root:
```bash
javac -d out src/models/*.java src/MyApplication.java
java -cp out MyApplication
```
