// Java progrma to find reverse only characters not numbers;
import java.util.*;
class ReverseWithoutNumbers {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
     String s = "omnl1kjih3hgfe45dcba";
     char [] ch =  s.toCharArray();
     int l = ch.length;
     char [] result = new char[l];
     
     for(int i=0;i<ch.length;i++){
       if(Character.isDigit(ch[i])){
           result[i] = ch[i];
       }  
     }
     int j = l-1;
     for(int i=0;i<ch.length;i++){
        
        if(!Character.isDigit(ch[i])){
          
          while(Character.isDigit(result[j]))  {
           j--;   
          }
          result[j] = ch[i];
          j--;
        }
     }
     
     System.out.println(Arrays.toString(result));
    }
}