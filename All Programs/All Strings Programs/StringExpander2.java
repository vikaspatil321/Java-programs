//Java program to print output DDDDDbbbMMMMLL for input D5B3M4L2
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringExpander2 {
    public static void main(String[] args) {
        String input = "D5b3M4L2";
        StringBuilder output = new StringBuilder();

        // Pattern: 1 letter followed by 1+ digits
        Pattern pattern = Pattern.compile("([A-Za-z])(\\d+)");
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            char letter = matcher.group(1).charAt(0);
            int count = Integer.parseInt(matcher.group(2));

            // Append the letter count times
            for (int i = 0; i < count; i++) {
                output.append(letter);
            }
        }

        System.out.println(output.toString()); // Output: DDDDDBBBMMMMLL
    }
}
