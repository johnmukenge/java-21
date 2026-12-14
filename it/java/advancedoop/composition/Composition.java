package it.java.advancedoop.composition;

public class Composition {

    public static void main(String[] args) {

        Monitor monitor = new Monitor("27-inch 4K", "Dell", 27, "3840x2160");
        Motherboard motherboard = new Motherboard("ASUS ROG Strix", "ASUS", 4, 2, "UEFI BIOS");
        ComputerCase computerCase = new ComputerCase("NZXT H510", "NZXT", "650W");

        PersonalComputer pc = new PersonalComputer("Gaming PC", "Custom Build", monitor, motherboard, computerCase);

        pc.powerUp();
    }
    
}
