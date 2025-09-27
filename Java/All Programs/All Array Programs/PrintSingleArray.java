//Java program to print single dimentional array

import java.util.*;
class PrintSingleArray {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int[] array = {1, 2, 3, 4, 5};
        
       
        //1st way to print array
        for(int a:array){
            System.out.println(a);
        }
        
        //2nd way to print array
        for(int i=0;i<array.length;i++){
            System.out.println(array[i]);
        }
        
    }
}