# Password Reset & Encapsulation Demo

A simple Java console application demonstrating **encapsulation** using `private` fields and public getter/setter methods to validate and update a password.

## How It Works

1. Displays the default stored password (`10`) via the `get()` method.
2. Prompts the user to enter a new numeric password.
3. Asks the user to re-enter the password inside the `set()` method to confirm it matches before updating.

## Project Structure

* **`Main`**: Handles initial user prompts and interacts with the `Demo` object.
* **`Demo`**: Encapsulates the `private` password variable and handles confirmation logic inside `set()`.




## Example Output

```text
Old password: 10
New password: 
1234
Enter again: 
1234
New password set complete.
```


* If the two entered passwords do not match, the program currently exits silently without updating the password.
