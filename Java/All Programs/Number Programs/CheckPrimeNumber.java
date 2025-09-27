//java program to check given number is prime or not
class CheckPrimeNumber {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int no=7;
        int temp = 0;
        
        for(int i=2;i<no;i++){
            
            if(no%i==0){
                temp = temp+1;
            }
        }
        
        if(temp==0){
            System.out.println(no+ "is prime number");
        }
        else{
             System.out.println(no+ "is not prime number");
        }
    }
}