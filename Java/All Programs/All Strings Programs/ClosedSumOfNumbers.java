// Write a Java program that takes a list of numbers and a target number, and prints the two numbers from the list whose sum is closest to the target.
class ClosedSumOfNumbers {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int min = Integer.MAX_VALUE;
        System.out.println(min);
           int[] arr = {-40, -5, 1, 3, 6, 7, 8, 20};
           int target = 5;
           int num1 = 0;
           int num2 = 0;
           
           
           for(int i=0;i<arr.length;i++){
               
               for(int j=i+1;j<arr.length;j++){
                   int sum = arr[i]+arr[j];
                   System.out.println(arr[i]+":" +arr[j]);
                   //System.out.println(sum);
                   //System.out.println(sum-target);
                   int diff = Math.abs(sum-target);
                   System.out.println("difference is "+diff);
                   
              if(diff<min){
                  System.out.println(diff);
                    System.out.println("max value " +min);
                 min = diff;
                 num1 = arr[i];
                 num2 = arr[j];
              }
               }
           }
           
           System.out.println(num1+":" +num2+" and diff is " +min );
    }
}