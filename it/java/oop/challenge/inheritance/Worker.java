package it.java.oop.challenge.inheritance;

public class Worker {
    private String name;
    private String birthDate;
    protected String endDate;// Will give a subclass access to the endDate field 

    public Worker() {}

    public Worker(String name, String birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    public int getAge() {
        // Assuming birthDate is in the format "YYYY-MM-DD"
        String[] parts = birthDate.split("-"); // Split the birthDate string into parts using "-" as the delimiter
        int birthYear = Integer.parseInt(parts[0]); // Extract the birth year from the first part of the split string
        int currentYear = java.time.LocalDate.now().getYear(); // Get the current year using the LocalDate class from the java.time package
        return currentYear - birthYear;
    }

    public double collectPay() {
        // Placeholder for pay calculation logic
        return 0.0;
    }

    public void terminate(String endDate) {
        this.endDate = endDate;
    }

    @Override
    public String toString() {
        return "Worker{" +
                "name='" + name + '\'' +
                ", birthDate='" + birthDate + '\'' +
                ", endDate='" + endDate + '\'' +
                '}';
    }
}
