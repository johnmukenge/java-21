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
    }
}
