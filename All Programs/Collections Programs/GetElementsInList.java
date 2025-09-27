
// Java program to get the elements of Linkedlist 
  
import java.io.*; 
import java.util.LinkedList; 
class GetElementsInList { 
    public static void main(String[] args) 
    { 
  
        // Creating LinkedList 
        LinkedList<String> gfg = new LinkedList<String>(); 
  
        // Adding values 
        gfg.add("GEEKS"); 
        gfg.add("FOR"); 
        gfg.add("GEEKS"); 
  
        System.out.println("LinkedList Elements : "); 
  
        for (int i = 0; i < gfg.size(); i++) { 
  
            // get(i) returns element present at index i 
            System.out.println("Element at index " + i 
                               + " is: " + gfg.get(i)); 
        } 
    } 
}