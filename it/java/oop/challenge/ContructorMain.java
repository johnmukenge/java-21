package it.java.oop.challenge;

public class ContructorMain {
    public static void main(String[] args) {
        
        CustomerChallenge customer = new CustomerChallenge("John Doe", "5000", "john.doe@example.com");
        System.out.println("Customer Name: " + customer.getName());

    }
}
