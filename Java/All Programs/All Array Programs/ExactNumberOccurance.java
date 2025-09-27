// Online Java Compiler
//Java program to find occurance of number and get exact occurance of number

import java.util.*;
class ExactNumberOccurance {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        
        int[] a = new int[]{1,2,2,2,3,4,5,5,6,6};
       
HashMap<Integer,Integer> countMap = new HashMap<Integer,Integer>();

// Count occurrences of each number
for(int num: a){
    System.out.println(num);
    countMap.put(num,countMap.getOrDefault(num,0)+1);
}
System.out.println(countMap);

// Print numbers that appear exactly twice
for(int num:countMap.keySet()){
   // System.out.println(num);
    if(countMap.get(num)==2){
        System.out.println("Number appear twice "+num);
    }
}    
    // Print numbers that appear exactly thrice
for(int num:countMap.keySet()){
   // System.out.println(num);
    if(countMap.get(num)==3){
        System.out.println("Number appear thrice " +num);
    }
}
}

       
    
}