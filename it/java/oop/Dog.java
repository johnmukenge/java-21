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

    // Overriding Rules:
    // 1. The method in the subclass must have the same name as the method in the superclass.
    // 2. The method in the subclass must have the same parameter list as the method in the superclass.
    // 3. The method in the subclass must have the same return type (or a subtype) as the method in the superclass.
    // 4. The method in the subclass must have the same or a less restrictive access modifier than the method in the superclass
    // 5. The method in the subclass cannot throw a broader checked exception than the method in the superclass.
    // 6. The method in the subclass can throw fewer or narrower checked exceptions than the method in the superclass.
    // 7. The method in the subclass can throw any unchecked exceptions, regardless of what the method in the superclass throws.
    // 8. The method in the subclass can be annotated with @Override to indicate that it is intended to override a method in the superclass. 
    // This is optional but recommended, as it helps catch errors at compile time if the method does not actually override a method in the superclass.

    // Overloading Rules:
    // 1. The method in the subclass must have the same name as the method in the superclass.
    // 2. The method in the subclass must have a different parameter list than the method in the superclass. 
    // This can be achieved by changing the number of parameters, the types of parameters, or the order of parameters.
    // 3. The method in the subclass can have a different return type than the method in the superclass. 
    // However, the return type must be compatible with the return type of the method in the superclass. 
    // This means that the return type of the method in the subclass must be a subtype of the return type of the method in the superclass.
    // 4. The method in the subclass can have a different access modifier than the method in the superclass. 
    // However, the access modifier of the method in the subclass must be at least as accessible as the access modifier 
    // of the method in the superclass. This means that if the method in the superclass is public, 
    // the method in the subclass must also be public. If the method in the superclass is protected, 
    // the method in the subclass can be protected or public. If the method in the superclass is package-private (no modifier), the method in the subclass can be package-private, protected, or public. If the method in the superclass is private, the method in the subclass can be private, package-private, protected, or public.
    // the method in the subclass can be package-private, protected, or public. If the method in the superclass is private, 
    // the method in the subclass can be private, package-private, protected, or public.
    // 5. The method in the subclass can throw different checked exceptions than the method in the superclass. 
    // However, the checked exceptions thrown by the method in the subclass must be compatible with the checked exceptions 
    // thrown by the method in the superclass. This means that the checked exceptions thrown by the method in the subclass 
    // must be a subtype of the checked exceptions thrown by the method in the superclass. The method in the subclass 
    // can also throw fewer checked exceptions than the method in the superclass
    // 6. The method in the subclass can throw any unchecked exceptions, regardless of what the method in the superclass throws.

    // Overriding vs Overloading:
    // Overriding is when a subclass provides a specific implementation of a method that is already defined in its superclass. 
    // The method in the subclass must have the same name, return type, and parameter list as the method in the superclass.
    // Overloading is when a class has multiple methods with the same name but different parameter lists.

    // Covariant Return Types:
    // Covariant return types allow a subclass to override a method in its superclass and change the
    // return type of the method to a subtype of the return type of the method in the superclass.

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
