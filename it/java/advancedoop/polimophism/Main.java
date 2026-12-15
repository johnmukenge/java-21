package it.java.advancedoop.polimophism;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Movie movie = new Movie("Star Wars");
        //movie.watchMovie(); // Output: Star Wars is a Movie film

        //Movie adventureMovie = new Adventure("Indiana Jones");
        //adventureMovie.watchMovie(); // Output: Indiana Jones is a Adventure film

        //Movie theMovie = Movie.getMovie("Adventure", "Star Wars");
        //System.out.println("" + theMovie.getClass().getSimpleName()); // Output: Adventure

        Scanner s = new Scanner(System.in);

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
        }
    }
    
}
