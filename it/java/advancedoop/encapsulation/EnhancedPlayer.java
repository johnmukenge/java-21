package it.java.advancedoop.encapsulation;

public class EnhancedPlayer {

    private String fullname;
    private int healthPercentage;
    private String weapon;

    public EnhancedPlayer(String fullname, int health, String weapon) {
        this.fullname = fullname;
        if(health <= 0) {
            this.healthPercentage = 1; // minimum value
        } else if(health > 100) {
            this.healthPercentage = 100; // maximum value
        } else {
            this.healthPercentage = health;
        }
        this.weapon = weapon;
    }

    public EnhancedPlayer(String name) {
        this(name, 100, "Sword"); // default values
    }

    public void loseHealth(int damage) {
        this.healthPercentage -= damage;
        if (this.healthPercentage <= 0) {
            System.out.println("Player knocked out of the game");
        }
    }

    public int healthRemaining() {
        return this.healthPercentage;
    }

    public void restoreHealth(int health) {
        this.healthPercentage += health;
        if(this.healthPercentage > 100) {
            System.out.println("Player restored to 100%");
            this.healthPercentage = 100;
        }
    }
}
