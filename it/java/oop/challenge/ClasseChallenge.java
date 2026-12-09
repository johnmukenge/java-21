package it.java.oop.challenge;

public class ClasseChallenge {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("123456", 1000.0, "John Doe", "john.doe@example.com", "123-456-7890");

        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Balance: " + account.getAccountBalance());
        System.out.println("Customer Name: " + account.getCustomerName());
        System.out.println("Email: " + account.getEmail());
        System.out.println("Phone Number: " + account.getPhoneNumber());
        System.out.println("--------------------------------------------------");
        account.deposit(500.0);
        System.out.println("--------------------------------------------------");
        account.withdraw(200.0);
        System.out.println("--------------------------------------------------");
        account.deposit(100.0);
        System.out.println("--------------------------------------------------");
        account.withdraw(800.0);
        System.out.println("--------------------------------------------------");

        BankAccount anotherAccount = new BankAccount();

        System.out.println(anotherAccount.toString());
    }
}
