package it.java.oop;

public class Dog extends Animal {
    private String earShape;
    private String tailShape;

    public Dog(){
        super("Dog", "Medium", 30);
    }

    public Dog(String type, double weight){
        super(type, "Medium", weight);
    }

    public Dog(String type, String size, double weight) {
        super(type, size, weight);
    }

    public Dog(String type, double weight, String earShape, String tailShape) {
        super(type, weight < 15 ? "small" : (weight < 35 ? "medium" : "large"), weight);
        this.earShape = earShape;
        this.tailShape = tailShape;
    }

    public String getEarShape() {
        return earShape;
    }

    

    @Override
    public void makeNoise() {
        if(type == "Wolf"){
            System.out.println("Ow Wooooo");
        }
        bark();
        System.out.println();
    }

    @Override
    public void move(String speed) {
        super.move(speed);
        //System.out.println("Dog walk, run, and wag their tail");
        if(speed.equals("slow")){
            walk();
            wagTail();
        } else if(speed.equals("fast")){
            run();
            bark();
        }
        System.out.println("");
    }

    private void bark() {
        System.out.println("Woof ");
    }

    private void run() {
        System.out.println("Dog Running ");
    }

    private void walk() {
        System.out.println("Dog Walking ");
    }

    private void wagTail() {
        System.out.println("Dog Wagging Tail ");
    }

    @Override
    public String toString() {
        return "Dog{" +
                "earShape='" + earShape + '\'' +
                ", tailShape='" + tailShape + '\'' +
                "} " + super.toString();
    }
    
}
