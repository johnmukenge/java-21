package it.java.oop.challenge;

public class CustomerChallenge {

    private String name;
    private String creditLimit;
    private String emailAdress;

    public CustomerChallenge(String name, String creditLimit, String emailAdress) {
        this.name = name;
        this.creditLimit = creditLimit;
        this.emailAdress = emailAdress;
    }

    public CustomerChallenge() {
        this("Default Name", "1000", "default@example.com");
    }

    public CustomerChallenge(String name, String emailAdress) {
        this(name, "1000", emailAdress);
    }

    public String getName() {
        return name;
    }

    public String getCreditLimit() {
        return creditLimit;
    }

    public String getEmailAdress() {
        return emailAdress;
    }

}
