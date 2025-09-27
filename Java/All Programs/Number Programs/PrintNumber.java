//Java program to print output
//1
//1 2 2
//1 2 2 3 3 3 
//1 2 2 3 3 3 4 4 4 4 
class PrintNumber {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        for(int i=1;i<=4;i++){
            
            for(int j=1;j<=i;j++){
                for(int k=1;k<=j;k++){
                    System.out.print(j +" ");
                }
            }
            System.out.println(" ");
        }
    }
}