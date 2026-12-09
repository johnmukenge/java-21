package it.java.oop;

public class StudentMain {
    public static void main(String[] args) {
        for(int i = 1; i <= 5; i++) {
            Student student = new Student("592300 " + i, 
            switch (i) {
                case 1 -> "John";
                case 2 -> "Alice";
                case 3 -> "Bob";
                case 4 -> "Eve";
                default -> "Anonymous";
            }, 
            "05/11/1995", 
            "Java MasterClass ");
            System.out.println(student);
        }

        System.out.println("--------------------------------------------------");

        Student pojoStudent = new Student("592300 6", "Charlie", "05/11/1995", "Java MasterClass");
        LPAStudent recordStudent = new LPAStudent("592300 6", "Charlie", "05/11/1995", "Java MasterClass");

        System.out.println("POJO Student: " + pojoStudent.getName() + " is taking " + pojoStudent.getClassList()); // fields are accessed using getter methods in the POJO class
        System.out.println("Record Student: " + recordStudent.name() + " is taking " + recordStudent.classList()); // fields are accessed using accessor methods generated for the record
    }
}
