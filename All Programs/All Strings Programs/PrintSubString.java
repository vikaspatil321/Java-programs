// Java program find unique substring from given string

import java.util.*;
class PrintSubString {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        String str = "abcab";
        HashMap<String,Integer> map = new HashMap<String,Integer>();
        for(int i=0;i<str.length();i++){
            
            for(int j=i+1;j<=str.length();j++){
               
               String sb = str.substring(i,j);
               if(map.containsKey(sb)){
                   map.put(sb,map.get(sb)+1);
               }else{
                   map.put(sb,1);
               }
            }
        }
        //print duplicate substirngs 
        for(String key: map.keySet()){
          if(map.get(key)>1){
             
System.out.println("duplcate substring is "+key+": with count " +map.get(key));
          }  
        }
        
          //print unique substirngs 
        for(String key: map.keySet()){
          if(map.get(key)  == 1){
             
System.out.println("Unique substring is "+key+": with count " +map.get(key));
          }  
        }
    
    }
}