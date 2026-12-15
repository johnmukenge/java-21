package it.java.advancedoop.polimophism.challenge;

public class Car {
    private String description;

    public Car(String description) {
        this.description = description;
    }

    public void startEngine() {
        System.out.println("Car -> startEngine " + description);
    }

    public void drive() {
        System.out.println("Car -> driving " + getClass().getSimpleName());
        runEngine();
    }

    protected void runEngine() {
        System.out.println("Car -> runEngine " + description);
    }
}

class GasPoweredCar extends Car {

    private double avgKmPerLitre;
    private int cylinders = 6;

    public GasPoweredCar(String description) {
        super(description);
    }

    public GasPoweredCar(String description, double avgKmPerLitre, int cylinders) {
        super(description);
        this.avgKmPerLitre = avgKmPerLitre;
        this.cylinders = cylinders;
    }

    @Override
    public void startEngine() {
        System.out.printf("Gas -> All %d cylinders are fired up, Ready%n", this.cylinders);
    }

    @Override
    public void drive() {
        System.out.printf("Gas -> usage exceeds the average: %.2f %n", this.avgKmPerLitre);
    }
}

class ElectricCar extends Car {

    private double avgKmPerCharge;
    private int batterySize;

    public ElectricCar(String description) {
        super(description);
    }

    public ElectricCar(String description, double avgKmPerCharge, int batterySize) {
        super(description);
        this.avgKmPerCharge = avgKmPerCharge;
        this.batterySize = batterySize;
    }

    @Override
    public void startEngine() {
        System.out.printf("BEV -> switch %d kWh battery on, Ready%n", this.batterySize);
    }

    @Override
    public void drive() {
        System.out.printf("BEV -> usage under the average: %.2f %n", this.avgKmPerCharge);
    }
}

class HybridCar extends Car {

    private double avgKmPerLitre;
    private int cylinders = 6;
    private int batterySize;

    public HybridCar(String description) {
        super(description);
    }

    public HybridCar(String description, double avgKmPerLitre, int cylinders, int batterySize) {
        super(description);
        this.avgKmPerLitre = avgKmPerLitre;
        this.cylinders = cylinders;
        this.batterySize = batterySize;
    }

    @Override
    public void startEngine() {
        System.out.printf("Hybrid -> All %d cylinders are fired up and %d kWh battery is on, Ready%n", this.cylinders, this.batterySize);
    }

    @Override
    public void drive() {
        System.out.printf("Hybrid -> usage below the average: %.2f %n", this.avgKmPerLitre);
    }
}
