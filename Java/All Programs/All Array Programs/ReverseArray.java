//Program to print the elements of an array in reverse order

public class EvenPosition {  
    public static void main(String[] args) {  
  
       import java.util.*;
class ReverseArray {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int []a ={19,2,3,4,5,6,7,8,9,9,8};
       int n = a.length;
       int j=n;
       
       int [] b = new int[n];
       
       for(int i=0;i<n;i++){
           
           b[j-1]=a[i];
           j=j-1;
           
       }
       //print elements in reverese array
       for(int k=0;k<n;k++){
           System.out.println(b[k]);
       }
       //print reverse array
       System.out.println(Arrays.toString(b));
       
       
    }
}
