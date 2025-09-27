//Java Program to convert hashSet into array 



import java.util.*;

public class HashSetToArray2 {
    public static void main(String args[]) {
      
      // Creating a HashSet object
      HashSet<String> hashset2 = new HashSet<String>();
      
      // Adding elements to HashSet object
      hashset2.add("Soccer");
      hashset2.add("Football");
      hashset2.add("Baseball");
      hashset2.add("Basketball");
      
      // Displaying HashSet elements 
      System.out.println("HashSet object contains: "+ hashset2);
      
      // Initializing an Array of HashSet size
      String[] array = new String[hashset2.size()];
      int index = 0;
      
      // Iterating over the HashSet and adding elements to the Array
      for (String element : hashset2)
      {
          array[index++] = element;
      }
      
      // Displaying Array elements
      System.out.println("Array object contains: ");
      for (String str: array) {
          System.out.println(str);
      }
    }
}