Classes in Java

A class in Java acts as a blueprint for creating objects and defining new data types.

It is not a physical entity but defines the structure and behavior of objects.

Classes do not occupy memory space directly.

// Define a class named Person
class Person {
    // Declare instance variables to store the person's name and age
    String name; // The name of the person
    int age;     // The age of the person

    // Constructor to initialize a Person object with a name and age
    public Person(String name, int age) {
        // Assign the provided name and age to the instance variables
        this.name = name;
        this.age = age;
    }
}
 
Properties of Java Classes
Fields/Attributes: Represent object characteristics, e.g., name or age.
Methods: Define object behaviours, performing tasks or manipulating data.
Encapsulation: Combines data and methods, hiding internal details.
Inheritance: Enables code reuse by inheriting from other classes.
Constructor: Initializes objects, ensuring they start in a predefined state.
--------------------------------------------------------------------------------

Declaring a Class in Java
 
A class in Java is declared using the class keyword.

It can include access modifiers such as public, private, or protected to define its visibility.

A class may optionally extend another class (inheritance) or implement one or more interfaces (polymorphism).

Example:

public class MyClass {  
    // Private attribute (field) to store data specific to the object
    private int myField;  

    // Public method to perform actions or define behavior
    public void myMethod() {  
        // Logic or operations can be implemented here
    }  
}
 

Components of Java Classes
1.Modifiers: Define visibility (public, private, etc.).
2.Class keyword: Declares a class.
3.Class name: Identifies the class, must be unique.
4.Superclass: A class can inherit characteristics from another class.
5.Interfaces: Specify methods a class must implement.

-------------------------------------------------------------------------------------------------------------
Q.What is the primary purpose of a constructor in a Java class?

A constructor is used to initialize an object and set its initial state, typically assigning values to instance variables. It is called automatically when an object is created.

Q.Which of the following statements about Java classes is NOT true?

The extends keyword is used for class inheritance, not object creation. Therefore, using the extends keyword is NOT a method to create an object in Java.

Q.Which property of Java classes allows combining fields and methods while hiding internal details?

Encapsulation combines data (fields) and behavior (methods) into a single unit, while restricting access to the internal implementation details. This ensures that the internal state of an object is protected and only accessible through well-defined interfaces.



