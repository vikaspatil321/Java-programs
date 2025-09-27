//program to find Floyd Traingle

//java program to find FloydTraingle traingle
import java.util.*;
class FloydTraingle {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int n=0;
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        
        for(int i=1;i<=num;i++){
            for(int j=1;j<=i;j++){
                System.out.print(n+" ");
                n++;
            }
            System.out.println();
        }
        
    }
}