# Private Method Delegation & Encapsulation Demo

A simple Java program demonstrating **encapsulation** and **indirect access** by exposing a `private` getter method through a `public` wrapper method.

## How It Works

1. `Demo` stores a `private static` variable (`password = 10`) and a `private` helper method (`get()`).
2. Because `Main` cannot directly call `get()`, it calls the `public` method `get_me()`.
3. `get_me()` delegates the request internally to `get()` and returns the value.

## Project Structure

* **`Main`**: Instantiates `Demo` and prints the retrieved value via `get_me()`.
* **`Demo`**: Restricts direct access to both the data (`password`) and the internal retrieval logic (`get()`).



## Expected Output

```text
10
```
