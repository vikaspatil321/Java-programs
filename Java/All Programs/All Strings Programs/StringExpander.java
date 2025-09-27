//Java program to print output DDDDDBBBMMMMLL for input D5B3M4L2

public class StringExpander {
    public static void main(String[] args) {
        String input = "D5B3M4L2";
        StringBuilder output = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char letter = input.charAt(i);

            if (Character.isLetter(letter)) {
                int count = 0;

                // Read one or more digits after the letter
                while (i + 1 < input.length() && Character.isDigit(input.charAt(i + 1))) {
                    i++;
                    count = count * 10 + Character.getNumericValue(input.charAt(i));
                }

                // Append the letter 'count' times
                for (int j = 0; j < count; j++) {
                    output.append(letter);
                }
            }
        }

        System.out.println(output.toString()); // Output: DDDDDBBBMMMMLL
    }
}
