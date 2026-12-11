package it.java.oop.challenge.inheritance;

public class Main {
    public static void main(String[] args) {
        // Create a Worker
        Worker worker = new Worker("John Doe", "1990-01-01");
        System.out.println("Worker Age: " + worker.getAge());

        // Create an Employee
        Employee employee = new Employee("Jane Smith", "1985-05-15", "2020-01-01");
        System.out.println("Employee Age: " + employee.getAge());
        employee.work();

        Employee employeeJoe = new Employee("Joe", "1995-05-15", "2015-01-01");
        System.out.println("Employee Age: " + employeeJoe.getAge());
        employeeJoe.work();

        // Create a SalariedEmployee
        SalariedEmployee Alice = new SalariedEmployee("Alice Johnson", "1980-03-10", "2015-06-01", 60000);
        System.out.println("Alice Monthly Paycheck $ :" + Alice.collectPay());
        Alice.retire("2023-12-31");
        System.out.println("Alice Monthly Paycheck After Retirement $ :" + Alice.collectPay());
        
        // Create an HourlyEmployee
        HourlyEmployee mary = new HourlyEmployee("Mary Brown", "1995-07-20", "2021-09-01", 20.0);
        mary.work();
        System.out.println("Mary Paycheck $ :" + mary.collectPay());
        mary.getDoublePay();
        System.out.println("Mary New Pay Rate: " + mary.collectPay());
    }
}
