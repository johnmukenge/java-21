package it.java.advancedoop.encapsulation.challenge;

public class Printer {

    private int tonerLevel;
    private int pagesPrinted;
    private boolean duplex;

    public Printer(int tonerLevel, boolean duplex) {
        this.tonerLevel = (tonerLevel >= 0 && tonerLevel <=100) ? tonerLevel : -1;
        this.pagesPrinted = 0;
        this.duplex = duplex;
    }

    public int addToner(int tonerAmount) {
        int tempAmount = tonerAmount + tonerLevel;
        if (tempAmount > 100 || tempAmount < 0) {
            return -1;
        }
        this.tonerLevel += tonerAmount;
        return this.tonerLevel;
    }

    public int printPages(int pages) {
        // How to calculate the number of pages printed based on duplex printing
        // If duplex printing is enabled, we can print two pages on one sheet of paper, so we need to divide the number of pages by 2 and round up to the nearest integer.
        // If duplex printing is disabled, we can print one page on one sheet of paper, so we just return the number of pages.
        int jobPages = (duplex) ? (pages / 2) + (pages % 2) : pages; // calculate pages for duplex printing
        this.pagesPrinted += jobPages;
        return jobPages;
    }

    public int getPagesPrinted() {
        return this.pagesPrinted;
    }

    public int getTonerLevel() {
        return this.tonerLevel;
    }
}
