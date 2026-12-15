package it.java.advancedoop.encapsulation;

public class Main {
    public static void main(String[] args) {

        //Player player = new Player();
        //player.name = "John";
        //player.health = 20;
        //player.weapon = "Sword";

        //int damage = 10;
        //player.loseHealth(damage);
        //System.out.println("Remaining health: " + player.healthRemaining());

        //player.loseHealth(11);
        //System.out.println("Remaining health: " + player.healthRemaining());

        // Problem with encapsulation: we can directly modify the health of the player from outside the class, 
        // which can lead to unexpected behavior.
        // For example, we can set the health to a negative value or a value greater than 100, which is not allowed in the game.
        //player.health = 200;
        //System.out.println("Remaining health: " + player.healthRemaining());

        // Solution: we can use encapsulation to protect the health of the player from being modified from outside the class.
        // We can make the health field private and provide public methods to access and modify it.

        EnhancedPlayer player = new EnhancedPlayer("John");
        System.out.println("Initial health: " + player.healthRemaining());

        EnhancedPlayer player2 = new EnhancedPlayer("Alice", 150, "Bow");
        System.out.println("Initial health: " + player2.healthRemaining());

        player.loseHealth(10);
        System.out.println("Remaining health: " + player.healthRemaining());

        // Benefit of encapsulation: we can control the access to the health field and prevent it from being modified from outside the class.
        // For example, we can set the health to a minimum value of 1 and a maximum value of 100, which is not allowed in the game.

        // Encapsulation Principles:
        // 1. Keep fields private: We keep the fields of a class private to prevent direct access from outside the class. 
        // This allows us to control how the fields are accessed and modified.
        // 2. Provide public methods: We provide public methods to access and modify the fields of a class.
        // This allows us to control how the fields are accessed and modified, and to enforce any rules or constraints on the fields.
        // 3. Use getters and setters: We use getters and setters to access and modify the fields of a class.
        // This allows us to control how the fields are accessed and modified, and to enforce any rules or constraints on the fields.
        // 4. Use constructors: We use constructors to initialize the fields of a class.
        // This allows us to control how the fields are initialized, and to enforce any rules or constraints on the fields.
        // 5. Use validation: We use validation to enforce any rules or constraints on the fields of a class.
        // This allows us to control how the fields are accessed and modified, and to enforce any rules or constraints on the fields.
        // 6. Use immutability: We use immutability to prevent the fields of a class from being modified after they are initialized.
        // This allows us to control how the fields are accessed and modified, and to enforce any rules or constraints on the fields.
        // 7. Use encapsulation to hide implementation details: We use encapsulation to hide the implementation details of a class from outside the class.
        // This allows us to control how the fields are accessed and modified, and to enforce any rules or constraints on the fields.
    }
}
