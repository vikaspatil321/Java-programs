//Java Program to Hashtable keySet() Method 

import java.util.Enumeration; 
import java.util.Iterator; 
import java.util.Hashtable; 
import java.util.Set; 
  
public class KeySet { 
  
    public static void main(String[] args) 
    { 
  
        // Creating an empty Hashtable 
        Hashtable<String, String> hash_t 
            = new Hashtable<String, String>(); 
  
        // Add mappings into the table 
        hash_t.put("1", "Geeks"); 
        hash_t.put("2", "For"); 
        hash_t.put("3", "Geeks"); 
  
        // Getting a Set of keys using 
        // keySet() method of Hashtable class 
        Set hash_set = hash_t.keySet(); 
  
        System.out.println( 
            "Set created from Hashtable Keys contains :"); 
  
        // Iterating through the Set of keys 
        Iterator itr = hash_set.iterator(); 
        while (itr.hasNext()) 
            System.out.println(itr.next()); 
    } 
}