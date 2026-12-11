package it.java.oop.challenge.inheritance;

public class Employee extends Worker {
    private long employeeId;
    private String hireDate;
    private static int employeeNo = 0; // Static variable to keep track of the number of employees

    public Employee(String name, String birthDate, String hireDate) {
        super(name, birthDate);
        this.employeeId = Employee.employeeNo++; // Assign a unique employee ID and increment the employee count
        this.hireDate = hireDate;
    }

    public static int getEmployeeCount() {
        return employeeNo;
    }

    @Override
    public double collectPay() {
        // Placeholder for pay calculation logic specific to employees
        return 0.0;
    }

    public void work() {
        System.out.println("Employee is working");
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", hireDate='" + hireDate + '\'' +
                '}' + super.toString();
    }
    
}
