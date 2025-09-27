import java.util.*;
class RemoveMultipleSpaces {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        String s = "I am vikas vikas vikas   patil";
        String s2 = s.replaceAll("[ ]+"," ");
        System.out.println(s2);
        
        String[] a = s2.split(" ");
       for(String word: a){
           System.out.println(word);
       }
    }
}