package it.java.oop;

public class DogExampleMain {
    public static void main(String[] args) {
        DogExample dog1 = new DogExample("Buddy");
        dog1.printDogId(); // Output: Dog's name is: Buddy

        // Both dog1 and dog2 share the same static variable 'name', so changing it in one instance affects the other.
        // So name is shared across all instances of the Dog class.

        // Creating a second Dog instance with a different name and age
        
        DogExample dog2 = new DogExample("Max", 2); // Creating a new instance of Dog that will change the static variable 'name' to "Max" for all instances of Dog
        dog2.printDogId(); // Output: Dog's name is: Max

        dog1.printDogId(); // Output: Dog's name is: Max

        // Calling the static method to print the dog's name
        DogExample.printDogName(); // Output: Dog's name is: Max

        // Calling the instance method to print the dog's age
        dog1.bark(); // Output: Woof! Woof!
        dog2.bark(); // Output: Woof! Woof!
    }
}
