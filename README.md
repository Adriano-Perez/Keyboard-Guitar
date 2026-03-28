# Keyboard-Guitar
Made a guitar string simulator in Java using ring buffer data structures and the Karplus-Strong algorithm. Conducted iterative testing to optimize audio performance. Applied object-oriented design principles to create modular, maintainable code for real-time keyboard-triggered sound synthesis.
## Files

| File | Description |
|------|-------------|
| `GuitarString.java` | Core string simulation using a ring buffer |
| `Guitar.java` | Interface for guitar implementations |
| `Guitar37.java` | 37-string guitar mapped to keyboard |
| `GuitarLite.java` | Simple 2-string guitar (A and C) |
| `GuitarHero.java` | Interactive guitar player |
| `TestString.java` | Unit tests for GuitarString |
| `StdAudio.java` | Audio library |
| `StdDraw.java` | Drawing/input library |

## Requirements

- Java JDK 8 or higher

## How to Run

### Test GuitarString
```bash
javac TestString.java
java TestString
```
> Requires `string.txt` in the same directory.

### Play Guitar (2 strings)
```bash
javac GuitarHero.java
java GuitarHero
```
> Press `a` or `c` on your keyboard to play notes.

### Play Guitar (37 strings)
```bash
javac Guitar37.java
java Guitar37
```
> Use the keyboard layout below to play notes.

## Keyboard Layout (Guitar37)
```
q2we4r5ty7u8i9op-[=zxdcfvgbnjmk,.;/' 
```
Each character maps to a different musical note, starting from a low pitch on the left to a high pitch on the right.

## Author
Adriano Perez
