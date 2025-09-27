//java program to find number traingle
import java.util.*;
class NumberTraingle {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        
        Scanner in  = new Scanner(System.in);
        int num = in.nextInt();
        
        for(int i=1;i<=num;i++){
            for(int j=1;j<=i;j++){
                System.out.print(" " +i+ " ");
            }
            System.out.print("\n");
        }
        
    }
}