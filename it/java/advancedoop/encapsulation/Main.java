package it.java.advancedoop.encapsulation;

public class Main {
    public static void main(String[] args) {

        Player player = new Player();
        player.name = "John";
        player.health = 20;
        player.weapon = "Sword";

        int damage = 10;
        player.loseHealth(damage);
        System.out.println("Remaining health: " + player.healthRemaining());

        player.loseHealth(11);
        System.out.println("Remaining health: " + player.healthRemaining());

        // Problem with encapsulation: we can directly modify the health of the player from outside the class, 
        // which can lead to unexpected behavior.
        // For example, we can set the health to a negative value or a value greater than 100, which is not allowed in the game.
        player.health = 200;
        System.out.println("Remaining health: " + player.healthRemaining());

        // Solution: we can use encapsulation to protect the health of the player from being modified from outside the class.
        // We can make the health field private and provide public methods to access and modify it.
        
    }
}
