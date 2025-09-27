//Find 3rd Largest Number in Array using Arrays

import java.util.*;  
public class ThirdLargestInArrayExample1{  
public static int getThirdLargest(int[] x, int total){  
Arrays.sort(x);  
return x[total-3];  
}  
public static void main(String args[]){  
int a[]={1,2,5,6,3,2};  
int b[]={44,66,99,77,33,22,55};  
System.out.println("Third Largest: "+getThirdLargest(a,6));  
System.out.println("Third Largest: "+getThirdLargest(b,7));  
}}  