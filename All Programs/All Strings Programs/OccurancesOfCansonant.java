// Java program to find occurances of Cansonants 

import java.util.*;
class OccurancesOfCansonant {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        String s = "Vikas Patil Pune";
        char ch[]  = s.toCharArray();
        
 HashMap<Character, Integer> map = new HashMap<Character, Integer>();
        
        for(char c: ch){
            //System.out.println(c);
            
            if(c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u' && c!= ' '){
                System.out.println(c);
                
                Integer i = map.get(c);
                
                if(i == null){
                    map.put(c,1);
                }else{
                    map.put(c,i+1);
                }
                
                
            }
        }
        for(Character  chr: map.keySet()){
            System.out.println("Print vowels with occurance");
            System.out.println(chr+" : " +map.get(chr));
        }
    }
}