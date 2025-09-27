//Java Program to convert arraylist into array using toArray()method
import java.util.*;

public class ConvertArrayListToArray4 {
    public static void main(String args[]) {
      // Instantiating and initializing ArrayList
      ArrayList<String> cities = new ArrayList<>();
      cities.add("Boston");
      cities.add("Dallas");
      cities.add("San jose");
      cities.add("Chicago");

      // ArrayList to String array conversion using toArray()
      String citinames[]=cities.toArray(new String[cities.size()]);

      // Printing elements using for-each loop
      for(String str : citinames) {
        System.out.println(str);      
      }
    }
}