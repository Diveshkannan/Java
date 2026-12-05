# Movie Inheritance & Constructor Chaining Demo

A simple Java program demonstrating **constructor chaining**, **instance initializer blocks**, and **single-level inheritance** using movie production details for *Odyssey*.

## Execution Flow

When `new Cast("Odyssey")` is called, Java executes blocks and constructors from the parent class down to the child class:

1. **`Team` Instance Initializer Block** – Prints the streaming partner.
2. **`Team` Constructor** – Prints the director and production studio.
3. **`Cast` Constructor** – Calls `super()` and prints the lead cast and movie title.

## Project Structure

* **`Main`**: Entry point that instantiates the `Cast` object.
* **`Team`**: Base class containing an instance initializer block and production details.
* **`Cast`**: Subclass extending `Team` that invokes `super()` and prints cast and movie details.


## Expected Output

```text
Streaming partner: Prime video
Director: Christopher Nolan
Production: Universal Pictures
Hero: Matt Damon
Heroine: Anne Hathaway
Movie: Odyssey
```
