// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class CheckRepeatAndNonRepeatUsingContainsKey {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
          String input = "qavabwbccdd";
 HashMap<Character, Integer> map = new HashMap<Character,Integer>();
          
          
          for(int i=0;i<input.length();i++){
              char ch = input.charAt(i);
              if(map.containsKey(ch)){
                  map.put(ch, map.get(ch)+1);
              }else{
                  map.put(ch,1);
              }
              
          }
          
          for(int j=0;j<input.length();j++){
              //first repeating
              char ch2 = input.charAt(j);
              if(map.get(ch2)>1){
                  System.out.println(ch2);
                  break;
                  
              }
          }
               
          for(int j=0;j<input.length();j++){
              //first not repeating
              char ch2 = input.charAt(j);
              if(map.get(ch2) == 1){
                  System.out.println(ch2);
                  break;
                  
              }
          }
    }
}