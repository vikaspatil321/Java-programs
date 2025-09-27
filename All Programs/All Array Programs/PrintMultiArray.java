//java progrma to print multidimentional array

import java.util.*;
class PrintMultiArray {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int[][] array = {{1, 2}, {3, 4}, {5,6}};
        
       
        //1st way to print array
        for(int i=0;i<array.length;i++){
            
            for(int j=0;j<array[i].length;j++){
                System.out.println(array[i][j]+" ");
            }
        }
        
        //2nd way to print array
        System.out.println(Arrays.deepToString(array));
    }
}