public class AllAboutString {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "World";
        String str3 = str1 + " " + str2; // Concatenation
        System.out.println(str3); // Output: Hello World

        String str4 = "Java Programming";
        System.out.println("Length of str4: " + str4.length()); // Length of the string
        System.out.println("Character at index 5: " + str4.charAt(5)); // Character at index 5
        System.out.println("Substring from index 5 to 11: " + str4.substring(5, 11)); // Substring from index 5 to 11

        String str5 = "   Trim this string   ";
        System.out.println("Before trim: '" + str5 + "'");
        System.out.println("After trim: '" + str5.trim() + "'"); // Trim whitespace

        String str6 = "java programming";
        System.out.println("Uppercase: " + str6.toUpperCase()); // Convert to uppercase
        System.out.println("Lowercase: " + str6.toLowerCase()); // Convert to lowercase

        String str7 = "Java is fun";
        System.out.println("Replace 'fun' with 'awesome': " + str7.replace("fun", "awesome")); // Replace substring

        String str8 = "apple,banana,cherry";
        String[] fruits = str8.split(","); // Split string into array
        System.out.println("Fruits:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        String str9 = "Hello World";
        System.out.println("Does str9 start with 'Hello'? " + str9.startsWith("Hello")); // Check if starts with
        System.out.println("Does str9 end with 'World'? " + str9.endsWith("World")); // Check if ends with

        printInformation(str9);
        printInformation("");
        printInformation("\t  \n");

        System.out.printf("Index of r = %d %n", str9.indexOf('r')); // Index of character 'r'
        System.out.printf("Index of world = %d %n", str9.indexOf("World")); // Index of substring "World"
        System.out.printf("Index of l = %d %n", str9.indexOf('l')); // Index of character 'l'
        System.out.printf("Index of l = %d %n", str9.lastIndexOf('l')); // Last index of character 'l'
        System.out.printf("Index of l = %d %n", str9.indexOf('l', 3)); // Index of character 'l' starting from index 3
        System.out.printf("Index of l = %d %n", str9.lastIndexOf('l', 8)); // Last index of character 'l' starting from index 8

        // String comparison
        String helloWorldLower = str9.toLowerCase();
        if (str9.equals(helloWorldLower)) {
            System.out.println("str9 is equal to helloWorldLower");
        }

        if (str9.equalsIgnoreCase(helloWorldLower)) {
            System.out.println("str9 match ignoring case to helloWorldLower");
        }

        if (str9.startsWith("Hello")) {
            System.out.println("str9 starts with Hello");
        }

        if (str9.endsWith("World")) {
            System.out.println("str9 ends with World");
        }

        if (str9.contains("World")) {
            System.out.println("str9 contains World");
        }

        if (str9.contentEquals("Hello World")) {
            System.out.println("value match exactly");
        }

        // String manipulation methods
        String birthDate = "25/11/1982";
        int startingIndex = birthDate.indexOf("1982");
        System.out.println("Starting index of 1982 = " + startingIndex);
        System.out.println("Birth year = " + birthDate.substring(startingIndex));

        System.out.println("Month = " + birthDate.substring(3, 5));

        String newDate = String.join("/", "25", "11", "1982");
        System.out.println("New date = " + newDate);

        newDate = "25";
        newDate = newDate.concat("/");
        newDate = newDate.concat("11");
        newDate = newDate.concat("/");
        newDate = newDate.concat("1982");
        System.out.println("New date = " + newDate);

        newDate = "25" + "/" + "11" + "/" + "1982";
        System.out.println("New date = " + newDate);

        newDate = "25".concat("/").concat("11").concat("/").concat("1982"); // method chainning
        System.out.println("New date = " + newDate);

        System.out.println(newDate.replace('/', '-'));
        System.out.println(newDate.replace("2", "00"));

        System.out.println(newDate.replaceFirst("/", "-"));
        System.out.println(newDate.replaceAll("/", "---"));

        System.out.println("ABC\n".repeat(3));
        System.out.println("-".repeat(20));

        System.out.println("ABC\n".repeat(3).indent(8));
        System.out.println("-".repeat(20));

        System.out.println("  ABC\n".repeat(3).indent(-2));
        System.out.println("-".repeat(20));

        // String vs StringBuilder
        String helloWorld = "Hello" + " World";
        // la variabile helloworld è di tipo String, quindi è immutabile. Ogni volta che si modifica la stringa, 
        // viene creata una nuova istanza di String in memoria.
        helloWorld.concat(" and Goodbye"); // This does not change helloWorld, as Strings are immutable
        printStringInformation(helloWorld);
        StringBuilder sb = new StringBuilder("Hello" + " World");
        // la variabile sb è di tipo StringBuilder, quindi è mutabile. Ogni volta che si modifica la stringa, 
        // viene modificata la stessa istanza di StringBuilder in memoria.
        sb.append(" and Goodbye"); // This changes the content of sb, as StringBuilder is mutable
        printStringInformation(sb);

        StringBuilder emptyStart = new StringBuilder(); // Default initial capacity of 16 characters
        emptyStart.append("a".repeat(17)); // Append 17 characters to exceed the default capacity, which will trigger a resize of the internal buffer
        StringBuilder emptyStart32 = new StringBuilder(32); // Initial capacity of 32 characters
        emptyStart32.append("a".repeat(17)); // Append 17 characters to the StringBuilder with initial capacity of 32, which will not trigger a resize of the internal buffer

        printStringInformation(emptyStart);
        printStringInformation(emptyStart32);

        StringBuilder builderPlus = new StringBuilder("Hello" + " World");
        builderPlus.append(" and Goodbye");

        builderPlus.deleteCharAt(16).insert(16, 'g'); // Delete character at index 16 and insert 'g' at index 16
        System.out.println(builderPlus);

        builderPlus.replace(16, 17, "G"); // Replace character at index 16 with 'G'
        System.out.println(builderPlus);

        builderPlus.reverse().setLength(7); // Reverse the string and set the length to 7
        System.out.println(builderPlus);


        
    }

    public static void printStringInformation(String string) {
        // Same length and content, but different types (String vs StringBuilder)
        System.out.println("String " + string);
        System.out.println("Length = " + string.length());
    }

    public static void printStringInformation(StringBuilder builder) {
        System.out.println("StringBuilder " + builder);
        System.out.println("Length = " + builder.length());
        System.out.println("Capacity = " + builder.capacity());
    }

    public static void printInformation(String string) {

        int length = string.length();
        System.out.printf("Length of the string = %d %n", length);

        if(string.isEmpty()) {
            System.out.println("The string is empty.");
            return;
        }

        if(string.isBlank()) {
            System.out.println("The string is blank.");
            return;
        }
        System.out.printf("Character at index 0 = %c %n", string.charAt(0));
        System.out.printf("Last char = %c %n", string.charAt(length - 1));
    }
}
