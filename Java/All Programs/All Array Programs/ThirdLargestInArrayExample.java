//Program to print third hisgest number from array

public class ThirdLargestInArrayExample{  
public static int getThirdLargest(int[] x, int total){  
int temp;  
for (int i = 0; i < total; i++)   
        {  
            for (int j = i + 1; j < total; j++)   
            {  
                if (x[i] > x[j])   
                {  
                    temp = x[i];  
                    x[i] = x[j];  
                    x[j] = temp;  
                }  
            }  
        }  
       return x[total-3];  
}  
public static void main(String args[]){  
int a[]={1,2,5,6,3,2};  
int b[]={44,66,99,77,33,22,55};  
System.out.println("Third Largest: "+getThirdLargest(a,6));  
System.out.println("Third Largest: "+getThirdLargest(b,7));  
}}  