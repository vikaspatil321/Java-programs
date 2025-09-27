//java program to find prime number from 20 and 50
class CheckPrimNumbers {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int min = 20;
        int max = 50;
        
        //take numbers from min to max
        
        while(min<max){
            int count  = checkPrimeNumber(min);
      if(count == 1){
          System.out.println(min+"is prime number");
      }
            min++;
            
        }
    }
        //return count to check prim number
        
        public static int checkPrimeNumber(int num){
               int flag = 0;  
             for(int i=2;i<=num;i++){
               if(num%i == 0){
                   flag++;
                 
               } 
            }
          
            return flag;
        }
    
}