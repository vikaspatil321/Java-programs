//program to sum of digits in number

class SumOfDigits {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int num = 545;
        int sum = 0;
        
        while(num!=0){
            //extract last digit 
            int lastDigit = num%10;
            //sum of all digits
            sum = sum+lastDigit;
            //remove last digit
            num = num/10;
            
            
        }
        System.out.println(sum);
        
    }
}