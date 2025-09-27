//Java Program to get size of map


import java.util.*;

public class HashMapSizeExample {
    public static void main(String args[]) {
      
      // Creating HashMap object with Integer keys and String values    
      HashMap<Integer,String> map = new HashMap<>();
      
      // Adding elements to the HashMap object
      map.put(1, "CocoCola");
      map.put(2, "Pepsi");
      map.put(3, "Thums Up");
      map.put(4, "Fanta");
      
      // Calculating the size of the HashMap using size() method
      System.out.println(" Size of the given HashMap is: "+ map.size());
    }
}