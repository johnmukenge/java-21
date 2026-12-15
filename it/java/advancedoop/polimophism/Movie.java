package it.java.advancedoop.polimophism;

public class Movie {

    /*
    Polimorphism is a fundamental concept in object-oriented programming that allows objects of different classes to be treated as objects of a common superclass. 
    It enables a single interface to represent different underlying forms (data types). 
    In Java, polymorphism is primarily achieved through method overriding and interfaces.

    */

    private String title;

    public Movie(String title) {
        this.title = title;
    }

    public void watchMovie() {
        String instanceType = this.getClass().getSimpleName(); // Get the simple name of the class (e.g., "Movie" or "ActionMovie")
        System.out.println(title + " is a " + instanceType + " film");
    }

    // What is Factory Method Pattern?
    // The Factory Method Pattern is a creational design pattern that provides an interface for creating objects
    // in a superclass, but allows subclasses to alter the type of objects that will be created.
    // In this case, the getMovie() method is a factory method that creates and returns
    // instances of different subclasses of Movie based on the provided type parameter.

    public static Movie getMovie(String type, String title) {
        return switch (type.toLowerCase().charAt(0)) {
            case 'a' -> new Adventure(title);
            case 'c' -> new Comedy(title);
            case 's' -> new ScienceFiction(title);
            default -> new Movie(title);
        };
    }

    @Override
    public String toString() {
        return "Movie{" +
                "title='" + title + '\'' +
                '}';
    }
}

class Adventure extends Movie {
 
    public Adventure(String title) {
        super(title);
    }

    @Override
    public void watchMovie() {
        super.watchMovie(); // Call the superclass method to print the title and type
        //String instanceType = this.getClass().getSimpleName(); // Get the simple name of the class (e.g., "Movie" or "Adventure")
        System.out.printf(" .. %s%n".repeat(3),
                    "Pleasant Scene", 
                    "Scary Music", 
                    "Something Bad Happens"); // // %s is a placeholder for the string representation of the object, %n is a newline character
    }

    public void watchAdventure() {
        System.out.println("Watching an Adventure movie: " + this.getClass().getSimpleName());
    }
}

class Comedy extends Movie {
 
    public Comedy(String title) {
        super(title);
    }

    @Override
    public void watchMovie() {
        super.watchMovie(); // Call the superclass method to print the title and type
        //String instanceType = this.getClass().getSimpleName(); // Get the simple name of the class (e.g., "Movie" or "Adventure")
        System.out.printf(" .. %s%n".repeat(3),
                    "Something funny happens", 
                    "Something even funnier happens", 
                    "Happy ending"); // // %s is a placeholder for the string representation of the object, %n is a newline character
    }

    public void watchComedy() {
        System.out.println("Watching a Comedy movie: " + this.getClass().getSimpleName());
    }
}

class ScienceFiction extends Movie {
 
    public ScienceFiction(String title) {
        super(title);
    }

    @Override
    public void watchMovie() {
        super.watchMovie(); // Call the superclass method to print the title and type
        //String instanceType = this.getClass().getSimpleName(); // Get the simple name of the class (e.g., "Movie" or "Adventure")
        System.out.printf(" .. %s%n".repeat(3),
                    "Bad Aliens do bad stuff", 
                    "Space Guys chase Aliens", 
                    "Planet Blows up"); // // %s is a placeholder for the string representation of the object, %n is a newline character
    }

    public void watchScienceFiction() {
        System.out.println("Watching a Science Fiction movie: " + this.getClass().getSimpleName());
    }
}

