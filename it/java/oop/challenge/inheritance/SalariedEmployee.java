package it.java.oop.challenge.inheritance;

public class SalariedEmployee extends Employee {
    private double annualSalary;
    private boolean isRetired;

    public SalariedEmployee(String name, String birthDate, String hireDate, 
                                double annualSalary) {
        super(name, birthDate, hireDate);
        this.annualSalary = annualSalary;
        this.isRetired = false;
    }

    @Override
    public double collectPay() {
        // Calculate monthly pay based on annual salary
        double payCheck = annualSalary / 26; // Assuming 26 pay periods in a year
        double adjustedPay = (isRetired) ? payCheck * 0.9 : payCheck; // If retired, reduce pay by 10%
        return (int) adjustedPay;
    }

    public void retire(String endDate) {
        super.terminate(endDate);
        isRetired = true;
    }
    
}
