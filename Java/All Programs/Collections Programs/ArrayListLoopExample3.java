//Java Program to iterate arraylist using Itereator
import java.util.*;

public class ArrayListLoopExample4
{
 public static void main (String[] args) 
 {
    ArrayList<Integer> al4 = new ArrayList<Integer>();
      al4.add(134);
      al4.add(734);
      al4.add(3634);
      al4.add(8934);
      al4.add(9734);

      /* Iterator Example for Traversing ArrayList */
      System.out.println("Using Iterator");
      Iterator it = al4.iterator();
      while (it.hasNext()) {
         System.out.println(it.next());
      }     
  }
} 