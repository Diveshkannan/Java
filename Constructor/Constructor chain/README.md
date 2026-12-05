# Movie Inheritance & Execution Order Demo

A simple Java program demonstrating **constructor chaining**, **instance initializer blocks**, and **single-level inheritance** using movie production details for *The Odyssey*.

## Overview

When an object of the subclass `Cast` is instantiated, Java executes initialization blocks and constructors in a specific top-down hierarchy:
1. Parent class (`Team`) **instance initializer block**
2. Parent class (`Team`) **constructor**
3. Child class (`Cast`) **constructor**

## Project Structure

* **`Main`**: Entry point of the application; instantiates the `Cast` object.
* **`Team`**: Base class containing production details and an instance initializer block.
* **`Cast`**: Subclass extending `Team` that calls `super()` and prints lead cast details.



## Expected Output

```text
Streaming partner: Prime video
Director: Christopher Nolan
Production: Universal Pictures
Hero: Matt Damon
Heroine: Anne Hathaway
```

