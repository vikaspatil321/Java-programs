//Java prigram to find maximum occurance of numnber and that number
import java.util.*;
class MaxOccurance2 {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int[] a1 = {1,2,3,4,5,2,7,7,7,9,9,9,9,9};
        HashMap<Integer, Integer> map = new HashMap<Integer,Integer>();
        
       for(int i=0;i<a1.length;i++){
      
      Integer k =  map.get(a1[i]);
      
      if(k==null){
          map.put(a1[i],1);
      }
      else{
          map.put(a1[i],1+k);  
      }
          
          
       }
       System.out.println(map);
       
       int max = 0;
       int maxNumber = -1;
       
       for(Map.Entry<Integer,Integer> m:map.entrySet()){
           Integer value = m.getValue();
           System.out.println(value);
           if(max<value){
               max = value;
               maxNumber = m.getKey();
           }
       }
       
       System.out.println("maxiumum occurance " +max);
        System.out.println("maxiumum occurance number is " +maxNumber);
      
       }
    }
