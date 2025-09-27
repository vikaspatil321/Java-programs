//Program to convert lower to upper case without using toUppercase()?
public class UpperCaseToLower {
    public static void toLowerCase(String a) {
        for (int i = 0; i < a.length(); i++) {
            char character = a.charAt(i);
            // Check if the character is an uppercase letter (A to Z)
            if (65 <= character && character <= 90) {
                // Convert to lowercase by adding 32 to the ASCII value
                character = (char)(character + 32);
            }
            System.out.print(character);
        }
    }

    public static void main(String[] args) {
        toLowerCase("Hello JAVA 123!");
    }
}
