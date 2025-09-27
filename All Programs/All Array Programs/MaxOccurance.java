//Java program to find and print the number with max occurrences 

import java.util.*;
class MaxOccurance {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        
        Integer[] array = {2, 3, 410, 2, 5, 2, 7, 2, 8, 9, 2, 7, 2, 2};
        
        HashMap<Integer,Integer> map = new HashMap<Integer,Integer>();
        
        for(Integer a: array){
         Integer i =    map.get(a);
         
         if(i==null){
             map.put(a,1);
         }
         
         else{
             map.put(a,i+1);
         }
        }
        
        System.out.println(map);
        
        int maxOccurance = 0;
        int Maxnumber  = -1;
        
        for(Map.Entry<Integer,Integer> hs:map.entrySet()){
            int value  = hs.getValue();
            System.out.println(value);
            
            if(value>maxOccurance){
               maxOccurance = value;
               int number =  hs.getKey();
               Maxnumber = number;
               
            }
        }
        System.out.println("maximum occurance" +maxOccurance);
          System.out.println("maximum occurance number is " +Maxnumber);
        
    }
}