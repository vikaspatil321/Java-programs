//Java program to find occurance and replace 2nd occurance word
public class ReplaceSecondOccurance {
    public static void main(String[] args) {
        String input = "India is my country and India is good India country";
        String wordToFind = "India";
        String wordToReplace = "America";

        int occurrenceCount = 0;
        int index = -1;
        int fromIndex = 0;

        // Loop to find 2nd occurrence
        while ((index = input.indexOf(wordToFind, fromIndex)) != -1) {
            occurrenceCount++;
            System.out.println("Before occurance is "+occurrenceCount);
            System.out.println("Before index  is "+index);
              System.out.println(" before fromindex  is "+fromIndex);
            if (occurrenceCount == 2) {
                break;
            }
            fromIndex = index + wordToFind.length();
              System.out.println("after occurance is "+occurrenceCount);
            System.out.println("after index  is "+index);
              System.out.println(" after fromindex  is "+fromIndex);
        }

        if (occurrenceCount == 2) {
            // Replace only the 2nd occurrence
            String before = input.substring(0, index);
            String after = input.substring(index + wordToFind.length());
            String result = before + wordToReplace + after;

            System.out.println("Original: " + input);
            System.out.println("Modified: " + result);
        } else {
            System.out.println("Less than 2 occurrences found.");
        }
    }
}
