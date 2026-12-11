package it.java.oop;

public class DogExample {
    private static String name;
    private int age;

    public DogExample(String name) {
        DogExample.name = name; // Using Dog.name to refer to the static variable name
        this.age = 0; // Default age is set to 0
    }

    public DogExample(String name, int age) {
        DogExample.name = name; // Using Dog.name to refer to the static variable name
        this.age = age;
    }

    public void printDogId() {
        System.out.println("Dog's name is: " + name + " and age is: " + age); //
    }

    // static method: can be called without creating an instance of the class
    public static void printDogName() {
        System.out.println("Dog's name is: " + name);
    }

    // instance method: can only be called on an instance of the class
    public void bark() {
        System.out.println("Woof! Woof!");
    }

    // Diagram for static or instance methods:
    // Should a method be static? -> Does it use fields (instance variables) or instance methods? 
    // If yes, it should probably be an instance method. If no, it should probably be static.
}
