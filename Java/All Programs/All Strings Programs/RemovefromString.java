import java.util.*;
class RemovefromString  {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
         String str1 = "vikaspatil";
        String str2 = "sit";
        
      HashSet<Character> set = new HashSet<Character>();
      
      for(int i=0;i<str2.length();i++){
          set.add(str2.charAt(i));
      }
      
      System.out.println(set);
      
      StringBuilder result = new StringBuilder();
      
      for(int j=0;j<str1.length();j++){
          
          char ch = str1.charAt(j);
        //  System.out.println(ch);
          if(!set.contains(ch)){
            System.out.println(ch);
            result.append(ch);
            
          }
      }
      
      System.out.println(result);
      
    }
}