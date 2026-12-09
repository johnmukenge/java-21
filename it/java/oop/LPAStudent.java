package it.java.oop;
public record LPAStudent(String id, String name, String dateOfBirth, String classList) {
    // Constructor is automatically generated for record classes, so we don't need to explicitly define it.
    // The fields are automatically final and private, and accessor methods are generated for each field.
    // The toString() method is also automatically generated, providing a string representation of the record.
    // Additional methods can be added if needed, but for a simple data carrier, the default behavior is often sufficient.
    // If you want to add custom behavior, you can define methods here.
}
