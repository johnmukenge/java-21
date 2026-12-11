package it.java.oop.challenge.inheritance;

public class HourlyEmployee extends Employee {
    private double hourlyPayRate;

    public HourlyEmployee(String name, String birthDate, String hireDate, double hourlyPayRate) {
        super(name, birthDate, hireDate);
        this.hourlyPayRate = hourlyPayRate;
    }

    @Override
    public double collectPay() {
        return hourlyPayRate * 40; // Assuming 40 hours worked in a week
    }

    public double getDoublePay() {
        return 2 * collectPay(); // Double the regular pay
    }
    
}
