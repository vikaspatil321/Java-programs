//Java program find first repeating or not repeating character from string
import java.util.*;
 
class ReaptingNonRepeatingChar {
    public static void main(String[] args)
    {
        String str = "geeksforgeeks";
        char [] ch = str.toCharArray();
        
        HashMap<Character,Integer> map = new HashMap<Character,Integer>();
        
        for(char c:ch){
            System.out.println(c);
          Integer i=  map.get(c);
          if(i==null){
              map.put(c,1);
          }
          else{
              map.put(c,i+1);
          }
        }
        System.out.println(map);
        //find first not repeating charcter 
        for(char s: ch){
            System.out.println(s);
            
            if(map.get(s)==1){
                System.out.println("first not repeating character is " +s);
                break;
            }
        }
        
        //find first repeating character 
        
        for(char s2:ch){
            if(map.get(s2)>1){
                System.out.println("first not repeating character is " +s2);
                break;
            }
        }
   
    }
}