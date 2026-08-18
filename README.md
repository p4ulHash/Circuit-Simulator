## ? The Assignment

The objective of this assignment was to develop a Java application capable of simulating and analyzing basic electrical circuits. The program models a circuit containing a voltage source, a protective resistor, and a configurable breadboard.

**Core Requirements:**
* **Dynamic User Input:** Use a `Scanner` to dynamically set the protective resistor's value and ensure it is strictly positive, outputting an error message if it is not.
* **Basic Calculations:** Calculate and display the electrical current and the power consumed at the protective resistor based on the user's input.
* **Interactive Circuit Configuration:** Prompt the user to configure the breadboard at runtime using a `switch-case` structure to select between three states: parallel capacitors ("cap"), parallel resistors ("res"), or short circuits ("short").
* **Component-Specific Logic:**
    * For capacitors: Calculate individual capacities based on physical properties (plate area and distance) and compute the total parallel capacity.
    * For resistors: Calculate the total equivalent resistance of the parallel circuit.
* **Error Handling:** Ensure the application handles invalid module configurations gracefully by printing meaningful error messages to the standard error stream.

## Author
**Paul Lang**
* GitHub: p4ulHash(https://github.com/p4ulHash)