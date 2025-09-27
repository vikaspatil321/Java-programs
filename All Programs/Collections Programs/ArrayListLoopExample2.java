//java program to iterate arryalist using advance for loop

import java.util.*;

public class ArrayListLoopExample2
{
 public static void main (String[] args) 
 {
      ArrayList<Integer> al2 = new ArrayList();
      al2.add(131);
      al2.add(71);
      al2.add(361);
      al2.add(891);
      al2.add(971);

      /* Advanced For Loop Example for iterating ArrayList*/   
      System.out.println("Using Advanced For Loop");   
      for (Integer num : al2) {         
        System.out.println(num);   
      }     
  }
} 
