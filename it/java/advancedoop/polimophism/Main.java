package it.java.advancedoop.polimophism;

public class Main {
    public static void main(String[] args) {

        //Movie movie = new Movie("Star Wars");
        //movie.watchMovie(); // Output: Star Wars is a Movie film

        //Movie adventureMovie = new Adventure("Indiana Jones");
        //adventureMovie.watchMovie(); // Output: Indiana Jones is a Adventure film

        //Movie theMovie = Movie.getMovie("Adventure", "Star Wars");
        //System.out.println("" + theMovie.getClass().getSimpleName()); // Output: Adventure

        /*Scanner s = new Scanner(System.in);

        while (true) {
            System.out.println("Enter the type of movie (A for Adventure, C for Comedy, S for ScienceFiction) or 'Q' to quit:");
            String type = s.nextLine();
            if ("Qq".contains(type)) { // Check if the input is 'Q' or 'q' and break the loop if it is
                break;
            }
            System.out.println("Enter the title of the movie:");
            String title = s.nextLine();
            Movie movie = Movie.getMovie(type, title);
            movie.watchMovie();
        }*/

        // Upcasting and Downcasting example
        Movie movie = Movie.getMovie("A", "Jaws");
        movie.watchMovie(); // Output: Jaws is a Adventure film

        Adventure adventureMovie = (Adventure) Movie.getMovie("A", "Indiana Jones"); // Upcasting: Assigning a subclass object to a superclass reference
        adventureMovie.watchMovie(); // Output: Indiana Jones is a Adventure film

        //Adventure anotherAdventureMovie = (Adventure) Movie.getMovie("C","Jurassic Park"); // Downcasting Error: Cannot cast Comedy to Adventure -> ClassCastException at runtime
        //anotherAdventureMovie.watchMovie();

        Object comedy = Movie.getMovie("C", "The Hangover"); // Upcasting: Assigning a subclass object to a superclass reference (Object)
        ((Comedy) comedy).watchMovie(); // Downcasting: Casting the Object reference back to Comedy to call the watchMovie() method
        //comedy.watchComedy(); // Error: Cannot resolve method 'watchComedy' in 'Object' -> Compile-time error
        ((Comedy) comedy).watchComedy(); // Downcasting: Casting the Object reference back to Comedy to call the watchComedy() method

        var airplane = Movie.getMovie("C", "Airplane"); // var is used to declare a variable with an inferred type based on the assigned value
        airplane.watchMovie(); // Output: Airplane is a Comedy film

        var plane = new Comedy("Airplane");
        plane.watchComedy(); // Output: Airplane is a Comedy film
        plane.watchMovie(); // Output: Airplane is a Comedy film
        //plane.watchAdventure(); // Error: Cannot resolve method 'watchAdventure' in 'Comedy' -> Compile-time error
        //((Adventure) plane).watchAdventure(); // Downcasting Error: Cannot cast Comedy to Adventure -> ClassCastException at runtime
        //((Adventure) plane).watchMovie(); // Downcasting Error: Cannot cast Comedy to Adventure -> ClassCastException at runtime
        //((ScienceFiction) plane).watchScienceFiction(); // Downcasting Error: Cannot cast Comedy to ScienceFiction -> ClassCastException at runtime
        //((ScienceFiction) plane).watchMovie(); // Downcasting Error: Cannot cast Comedy to ScienceFiction -> ClassCastException at runtime
        //((Movie) plane).watchScienceFiction(); // Downcasting Error: Cannot cast Comedy to ScienceFiction -> ClassCastException at runtime
        //((Movie) plane).watchAdventure(); // Downcasting Error: Cannot cast Comedy to Adventure -> ClassCastException at runtime
        //((Movie) plane).watchComedy(); // Downcasting Error: Cannot cast Comedy to Comedy -> ClassCastException at runtime
        //((Movie) plane).watchMovie();
        //((Movie) plane).watchScienceFiction(); // Downcasting Error: Cannot cast Comedy to ScienceFiction -> ClassCastException at runtime
        //((Movie) plane).watchAdventure(); // Downcasting Error: Cannot cast Comedy to Adventure -> ClassCastException at runtime

        // Run Time vs Compile Time Polymorphism
        // Polimorphism let us write code once and use it in different ways. It allows us to define a method in a superclass and override it in subclasses, 
        // providing different implementations for the same method signature. This enables us to treat objects of different subclasses as objects of the superclass, 
        // allowing for flexibility and extensibility in our code.

        // Compile Time Polymorphism (Method Overloading)
        // Compile time polymorphism is achieved through method overloading, where multiple methods have the same name but different parameter lists. 
        // The method to be called is determined at compile time based on the arguments
        // passed to the method. This allows for different behaviors based on the number or types of arguments provided.

        // Different types of polymorphism in Java:
        // 1. Compile-time polymorphism (method overloading): It allows multiple methods with the same name but different parameter lists within the same class. The method to be called is determined at compile time based on the arguments passed.
        // 2. Runtime polymorphism (method overriding): It allows a subclass to provide a specific implementation of a method that is already defined in its superclass. The method to be called is determined at runtime based on the object's actual type.

        Object unknownObject = Movie.getMovie("C", "Airplane");
        if (unknownObject.getClass().getSimpleName().equals("Comedy")) { // Check if the simple name of the class is "Comedy"
            Comedy comedyMovie = (Comedy) unknownObject; // Downcasting: Casting the Object reference back to Comedy to call the watchComedy() method
            comedyMovie.watchComedy(); // Output: Airplane is a Comedy film
        } else if (unknownObject instanceof Adventure) {
            ((Adventure) unknownObject).watchAdventure(); // Downcasting: Casting the Object reference back to Adventure to call the watchAdventure() method
        } else if (unknownObject instanceof ScienceFiction scienceFictionMovie) { //
            scienceFictionMovie.watchScienceFiction();
        } else {
            System.out.println("Unknown movie type");
        }

    }
    
}
