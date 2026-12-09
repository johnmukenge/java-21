package it.java.oop.challenge;

public class BankAccount {

    private String accountNumber;
    private double accountBalance;
    private String customerName;
    private String email;
    private String phoneNumber;

    // Overloading and Chaining
    // Having multiple constructors is called constructor overloading, and it allows us to create objects in different ways.

    public BankAccount() {
        // Constructor chaining: Calling the constructor with parameters from the constructor with no parameters
        // this() must be the first statement in the constructor
        this("56789", 2.50, "Default name", "Default address", "Default phone");
        System.out.println("Account constructor with no parameters called");
    }

    public BankAccount(String accountNumber, double accountBalance, String customerName, String email, String phoneNumber) {
        System.out.println("Account constructor with parameters called");
        // Assignating the values to the instance of the class that we are creating
        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
        this.customerName = customerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public BankAccount(String customerName, String email, String phoneNumber) {
        // Constructor chaining: Calling the constructor with parameters from the constructor with 3 parameters
        this("99999", 100.55, customerName, email, phoneNumber);
        System.out.println("Account constructor with 3 parameters called");
    }

    public void deposit(double amount) {
        if (amount > 0) {
            accountBalance += amount;
            System.out.println("Deposited: " + amount + ", New Balance: " + accountBalance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        //Or we can do: accountBalance -amount < 0 -> Insufficient funds
        if (amount > 0 && amount <= accountBalance) {
            accountBalance -= amount;
            System.out.println("Withdrew: " + amount + ", New Balance: " + accountBalance);
        } else {
            System.out.println("Insufficient funds or invalid amount.");
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "accountNumber='" + accountNumber + '\'' +
                ", accountBalance=" + accountBalance +
                ", customerName='" + customerName + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }

}   