package it.java.advancedoop.encapsulation.challenge;

public class PrinterMain {
    public static void main(String[] args) {
        Printer printer = new Printer(50, false); // Create a Printer object with initial toner level of 50 and duplex printing disabled
        System.out.println("Initial toner level: " + printer.getTonerLevel());
        System.out.println("Initial pages printed: " + printer.getPagesPrinted());

        int tonerAdded = printer.addToner(30);
        if (tonerAdded != -1) {
            System.out.println("Toner added successfully. New toner level: " + tonerAdded);
        } else {
            System.out.println("Failed to add toner. Toner level out of range.");
        }

        int pagesToPrint = 5;
        int pagesPrinted = printer.printPages(pagesToPrint);
        System.out.printf("Pages printed: %d, Printer Total: %d %n", pagesPrinted, printer.getPagesPrinted());

        pagesPrinted = printer.printPages(10);
        System.out.printf("Pages printed: %d, Printer Total: %d %n", pagesPrinted, printer.getPagesPrinted());
    }
}
