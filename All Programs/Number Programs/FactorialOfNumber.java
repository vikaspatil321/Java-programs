//program to find factorial of number

import java.util.*;
class FactorialOfNumber {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        
        Scanner in  = new Scanner(System.in);
        int result = 1;
        int num = in.nextInt();
        while(num!=0){
            result = result*num;
            // System.out.println(result);
             // System.out.println(num);
            num--;
        }
        System.out.println(result);
    }
}