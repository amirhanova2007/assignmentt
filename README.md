# Assignment 2 – Vehicle Management System

## A. Project Overview
This project demonstrates Object-Oriented Programming principles using Java.
The system models different types of vehicles using inheritance and abstraction.
A Driver class is used to demonstrate composition and aggregation.

Key concepts used:
- Inheritance
- Abstract classes
- Method overriding
- Composition and aggregation
- Polymorphism
- Arrays of superclass objects

---

## B. Class Hierarchy

### Vehicle (Abstract Superclass)
Fields:
- brand (String)
- year (int)
- driver (Driver)

Methods:
- startEngine() – abstract
- stopEngine() – abstract
- displayInfo() – concrete

### Subclasses
- Car
- Motorcycle
- Truck

Each subclass:
- Extends Vehicle
- Uses super() in constructor
- Overrides startEngine() and stopEngine()

### Driver Class
Represents a driver that can be assigned to multiple vehicles.
Demonstrates aggregation.

Access modifiers:
- private for encapsulation
- protected for inheritance access

---
D. Program Output

The program:

Starts each vehicle

Displays vehicle info

Displays assigned driver info

Stops each vehicle

(Screenshots should be added here)

E. Reflection

Inheritance simplified the design by allowing all vehicles to share common fields
and methods in the Vehicle superclass. This reduced code duplication and made
the system easier to extend.

Method overriding allowed each vehicle type to have its own engine behavior
while still using the same interface. The main challenge was correctly using
protected access and understanding when to use composition versus aggregation.

## C. Instructions to Compile and Run

```bash
javac *.java
java Main
