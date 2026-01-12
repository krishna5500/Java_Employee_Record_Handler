// Abstract class to achieve Abstraction
abstract class Person {
    protected int id;      // Employee ID
    protected String name; // Employee Name

    // Constructor to initialize common properties
    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Abstract method to be implemented by child class
    public abstract void display();
}
