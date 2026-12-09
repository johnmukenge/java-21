package it.java.oop;

public class Car {
    
    private String make;
    private String model;
    private String color;
    private int doors;
    private boolean convertible;

    public Car(String make, String model, String color, int doors, boolean convertible) {
        this.make = make;
        this.model = model;
        this.color = color;
        this.doors = doors;
        this.convertible = convertible;
    }

    public String getModel() {
        return model;
    }

    // this: è un riferimento all'oggetto corrente della classe Car. Viene utilizzato per distinguere tra la variabile di istanza model e il parametro del metodo setModel, 
    // che ha lo stesso nome. In questo caso, this.model si riferisce alla variabile di istanza della classe Car, 
    // mentre model si riferisce al parametro del metodo setModel.
    public void setModel(String model) {
        this.model = model;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        if( make == null || make.isEmpty()) {
            throw new IllegalArgumentException("Sconosciuto");
        }
        String lowerCaseMake = make.toLowerCase();
        switch (lowerCaseMake) {
            case "toyota", "honda", "ford", "chevrolet" -> this.make = make;
            default -> {
                this.make = " Unsupported ";
            }
        }
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getDoors() {
        return doors;
    }

    public void setDoors(int doors) {
        this.doors = doors;
    }

    public boolean isConvertible() {
        return convertible;
    }

    public void setConvertible(boolean convertible) {
        this.convertible = convertible;
    }

    // Il metodo toString() è un metodo speciale in Java che viene utilizzato per ottenere una rappresentazione testuale di un oggetto.
    // Override indica che stiamo sovrascrivendo il metodo toString() della classe Object, che è la superclasse di tutte le classi in Java.
    // Stiamo usando uno dei pilastri della OOP che è l'override dei metodi per fornire una rappresentazione personalizzata del nostro oggetto.
    @Override
    public String toString() {
        return "Car{" +
                "make='" + make + '\'' +
                ", model='" + model + '\'' +
                ", color='" + color + '\'' +
                ", doors=" + doors +
                ", convertible=" + convertible +
                '}';
    }
}