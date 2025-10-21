# Sprint 1 – Task 7: Annotations

## 📄 Description
This repository contains the complete solution for **Task 7 – Annotations** of *Sprint 1 (Java Back-End)* at IT Academy.

The project includes:
- **Level 1:** Demonstration of built-in annotations (`@Override`, `@Deprecated`, `@SuppressWarnings`).
- **Levels 2 & 3:** Creation and execution of a **custom annotation** (`@JsonSerializable`) using **Java Reflection**.


## Objectives
- Understand the purpose and use of built-in annotations in Java.
- Apply `@Override`, `@Deprecated`, and `@SuppressWarnings` in real examples.
- Learn how to create a **custom annotation** with parameters.
- Use **Java Reflection** to detect and process annotations at runtime.
- Implement clean and maintainable code following IT Academy’s good practices.
- Demonstrate understanding through two real scenarios:
    -  *Workers Salary System* (Level 1)
    - 🍸 *Cordoban Cocktail Championship* (Levels 2 & 3)


## Level 1 – Workers Salary System

### Exercise 1 – @Override Demonstration
Implements a small hierarchy of classes to demonstrate how annotations modify and validate inheritance behavior.

- **Worker**: Base class with attributes `name`, `lastName`, and `hourlyRate`.
- **OnlineWorker**: Extends `Worker`, adds a fixed internet flat rate.
- **OnsiteWorker**: Extends `Worker`, includes a static attribute `gasolineCost`.

Each subclass overrides the method `calculateSalary(int hoursWorked)` using the `@Override` annotation to show polymorphic behavior.

### Exercise 2 – @Deprecated and @SuppressWarnings
Adds deprecated methods to simulate old functionality:
- `showInternetInfo()` (OnlineWorker)
- `showTransportInfo()` (OnsiteWorker)

These are invoked from a `Runner` class while suppressing compiler warnings using `@SuppressWarnings("deprecation")`.

This level highlights how annotations improve code readability, maintainability, and communication between developers.

## Levels 2 & 3 – Custom Annotation + Reflection

### Exercise – @JsonSerializable and Reflection API
Implements a custom annotation to serialize a Java object into a JSON file, combining Levels 2 and 3 into one complete project.

The program humorously simulates **The Cordoban International Cocktail Championship** (*Córdoba, Argentina 🇦🇷*),  
where four contestants present their unique drinks made with Fernet, Coke, and Pritty.

The custom annotation is defined as:
```java```
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface JsonSerializable {
    String directory();
}

## Technologies Used
- Java 21  
- IntelliJ IDEA  
- Java Reflection API  
- Custom Annotations  
- Object-Oriented Programming (OOP)  
- File I/O (FileWriter)  
- Clean Code principles (fail-fast, single responsibility)

## Author Notes

This project unites technical learning with cultural humor.  
Through annotations and reflection, it demonstrates how Java can manage metadata dynamically  
and serialize objects effectively.

Developed as part of IT Academy’s Back-End Java specialization.  
All cultural names and drinks are intentionally preserved in Spanish  
to reflect Cordoban identity and humor. 

##

👨‍💻 **Author:** Emiliano Negro 
 
🚀 Happy coding! Salud! 🧉
