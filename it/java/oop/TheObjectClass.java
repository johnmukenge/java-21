package it.java.oop;

public class TheObjectClass extends Object {
    public static void main(String[] args) {
        // Object is the superclass of all classes in Java
        SimpleStudent student = new SimpleStudent("John", 20);
        System.out.println(student.toString());
        // Se non ci fosse il metodo toString() nella classe SimpleStudent, 
        // verrebbe chiamato il metodo toString() della classe Object, c
        // he restituisce una rappresentazione della stringa dell'oggetto, 
        // che include il nome della classe e l'hashcode dell'oggetto.

        PrimarySchoolStudent primaryStudent = new PrimarySchoolStudent("Alice", 10, "Bob");
        System.out.println(primaryStudent.toString());
        
    }
}

class SimpleStudent {
    private String name;
    private int age;

    public SimpleStudent(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /*@Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }*/
    @Override
    public String toString() {
        return name + " is " + age;
    }
}

class PrimarySchoolStudent extends SimpleStudent {
    private String parentName;

    public PrimarySchoolStudent(String name, int age, String parentName) {
        super(name, age);
        this.parentName = parentName;
    }

    @Override
    public String toString() {
        return super.toString() + " and has a parent named " + parentName;
    }
}
