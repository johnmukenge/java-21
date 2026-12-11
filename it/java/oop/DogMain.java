package it.java.oop;

public class DogMain {
    public static void main(String[] args) {
        Animal animal = new Animal("Generic Animal", "Huge", 400);
        doAnimalStuff(animal, "slow");

        Dog dog = new Dog();
        doAnimalStuff(dog, "fast");

        Dog yorkie = new Dog("Yorkie", 15);
        doAnimalStuff(yorkie, "fast");

        Dog retriver = new Dog("Labrador Retriever", 65, "Floppy", "Swimmer");
        doAnimalStuff(retriver, "slow");

        Dog wolf = new Dog("Wolf", 40);
        doAnimalStuff(wolf, "slow");

        Fish goldie = new Fish("Goldfish", 0.25, 2, 3);
        doAnimalStuff(goldie, "fast");
    }

    public static void doAnimalStuff(Animal animal, String speed) {
        System.out.println("Animal type: " + animal.getType());
        System.out.println("Animal size: " + animal.getSize());
        System.out.println("Animal weight: " + animal.getWeight());
        animal.move(speed);
        animal.makeNoise();
        System.out.println("- - - - - - - - - - - - - - - - - - - ");
    }
}
