package it.java.oop;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", "Corolla", "Red", 4, false);
        System.out.println("Car model: " + car.getModel());
        System.err.println("Car make: " + car.getMake());

        car.setMake("Maseratti");
        System.out.println("Updated car model: " + car.getModel());
        System.err.println("Updated car make: " + car.getMake());

        // variabile non inizializzata
        // Compila ma genera un'eccezione NullPointerException a runtime
        Car car2 = null;
        car2.setMake("Porsche");
        car2.setModel("Carrera");
        car2.setDoors(2);
        car2.setColor("Blue");

        System.out.println("Car2 model: " + car2.getModel());
        System.err.println("Car2 make: " + car2.getMake());
    }
}