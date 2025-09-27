import java.util.ArrayList;
import java.util.List;

public class WordOccurrencesWithIndex {

    public static void main(String[] args) {
        String sentence = "Java is great. Java is fast. Java is everywhere.";
        String wordToFind = "Java";

        List<Integer> indexes = new ArrayList<>();
        int index = 0;
        int count = 0;

        while ((index = sentence.indexOf(wordToFind, index)) != -1) {
            indexes.add(index);
            count++;
            index += wordToFind.length(); // move past current match
        }

        System.out.println("Word: " + wordToFind);
        System.out.println("Total occurrences: " + count);

        if (count > 0) {

           //Find all occurances  

for(int i = 0;i<indexes.size();i++){
        System.out.println(i+" is " +indexes.get(i));
    
}

//Find third occurances 

for(int i = 0;i<indexes.size();i++){
    if(i == 2){
        System.out.println("third occurance is " +indexes.get(i));
    }
}
        } else {
            System.out.println("Word not found in the sentence.");
        }
    }
}
