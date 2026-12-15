package it.java.advancedoop.polimophism.challenge;

public class CarMain {
    public static void main(String[] args) {

        /*
        We creating a polimorphic behavior by using the Car class as a reference type and creating objects of its subclasses (GasPoweredCar, ElectricCar, and HybridCar). 
        This allows us to treat different types of cars uniformly while still invoking their specific implementations of the startEngine() and drive() methods.
        */
        Car gasCar = new Car("2022 Blue Ferrari 296 GTS");
        runRace(gasCar);

        Car ferrari = new GasPoweredCar("2022 Blue Ferrari 296 GTS", 15.4, 6);
        runRace(ferrari);

        Car tesla = new ElectricCar("2022 Tesla Model S", 568, 75);
        runRace(tesla);

        Car toyota = new HybridCar("2022 Toyota Prius", 16.0, 8, 8);
        runRace(toyota);
    }

    public static void runRace(Car car) {
        car.startEngine();
        car.drive();
    }
}
