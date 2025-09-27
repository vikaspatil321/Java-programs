import java.util.stream.IntStream;
import java.util.*;
class ContainsArray {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int[] num = {1, 2, 3, 4, 5};
        int toFind = 3;
        boolean b =false;
     
     //1st way   
        for(int a: num){
            if(a==toFind){
               b = true; 
            }
        }
        
        if(b==true){
            System.out.println("given number contains in array");
        }else{
           System.out.println("given number not contains in array"); 
        }
       
          //2nd way
       boolean s = IntStream.of(num).anyMatch(n -> n == toFind) ;
       
       if(s==true){
            System.out.println("contains");
       }else{
           System.out.println("not contains");
       }
       
         //3rd way
       //Array of string
       
  String[] strings = {"One","Two","Three","Four","Five"};
    String Find= "Four";

    boolean found = Arrays.stream(strings).anyMatch(t -> t.equals(Find));

    if(found)
      System.out.println(Find + " is found.");
    else
      System.out.println(Find + " is not found.");
        
    }
}