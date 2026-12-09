package it.java.oop;

public class HouseMain {
    public static void main(String[] args) {
        House blueHouse = new House("Blue"); // create a new instance of House with color "Blue"
        House anotherHouse = blueHouse; // Reference assignment, both variables point to the same object
        // It's like having two fisical paper refering to the same fisical address

        System.out.println("House " + blueHouse.getColor());// blue
        System.out.println("Another House " + anotherHouse.getColor()); // blue

        anotherHouse.setColor("Red");
        // Since both variables point to the same object, changing the color through one reference affects the other
        // so even if we change the color of anotherHouse, it will also change the color of blueHouse because they are both pointing to the same object in memory.
        System.out.println("House " + blueHouse.getColor());// red
        System.out.println("Another House " + anotherHouse.getColor()); // red

        House greenHouse = new House("Green");
        anotherHouse = greenHouse; // Now anotherHouse points to a different object (greenHouse), 
        // so changing its color won't affect blueHouse anymore
        System.out.println("House " + blueHouse.getColor()); // red
        System.out.println("Another House " + anotherHouse.getColor()); // green
        System.out.println("Green House " + greenHouse.getColor()); // green
    }
}
