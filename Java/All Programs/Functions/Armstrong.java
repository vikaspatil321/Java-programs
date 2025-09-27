//Java program to find armstarong number from specific range

class Armstrong {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int min = 152;
        int max = 999;
        
        while(min<=max){
        int arm = checkArmstrong(min);
        if(min == arm){
            System.out.println(arm);
        }
            min++;
        }
    }
    
    
    public static int checkArmstrong(int num){
        int armnumber = 0;
        while(num!=0){
            int rem = num%10;
            armnumber=armnumber+(int)Math.pow(rem,3);
            num = num/10;
            
        }
        return armnumber;
        
        
    }
}