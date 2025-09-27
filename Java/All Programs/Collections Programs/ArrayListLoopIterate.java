//Java Program to Rotate Elements of the List
import java.util.*;

public class ArrayListLoopIterate
{
 public static void main (String[] args) 
 {
      ArrayList<Integer> al = new ArrayList();
      al.add(13);
      al.add(7);
      al.add(36);
      al.add(89);
      al.add(97);

      /*For Loop Example for traversing ArrayList*/
      System.out.println("Using For Loop");
      for (int counter = 0; counter < al.size(); counter++) {   
        System.out.println(al.get(counter));   
      }     
  }
} 