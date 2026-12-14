public class StringFormatting {
    public static void main(String[] args) {
        String bulletIt = "Print a Bulleted of List" + 
        "\t\u2022 First Point" +
        "\t\t\u2022 Sub Point";

        System.out.println(bulletIt);

        String testBlock = """
            Print a Bulleted of List: 
            \u2022 First Point
            \t\u2022 Sub Point
        """; // Java 15+ feature: Text Blocks

        System.out.println(testBlock);

        int age = 25;
        System.out.printf("Your age is %d%n", age); // Correct way to format strings in Java
        
        int yearOfBirth = 2026 - age;
        System.out.printf("\nAge = %d, Year of Birth = %d%n", age, yearOfBirth); // Using printf for formatted output

        System.out.printf("Your age is %.2f%n", (float) age);

        for (int i = 1; i <= 100000; i *=10) {
            System.out.printf("Printing %d %n", i);
        }

        for (int i = 1; i <= 100000; i *=10) {
            System.out.printf("Printing %6d %n", i);
        }

        String formattedString = String.format("Your age is %d", age);
        System.out.println(formattedString);

        String formattedString2 = "Your age is %d".formatted(age);
        System.out.println(formattedString2);

    }
}
