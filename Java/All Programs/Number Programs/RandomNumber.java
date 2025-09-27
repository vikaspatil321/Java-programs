import java.util.concurrent.ThreadLocalRandom;
class RandomNumber {
    
    public static int getRandonNumber(int min, int max){
        
      return ThreadLocalRandom.current().nextInt(min, max+1);  
        
    }
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int min=1;
        int max = 10;
        System.out.println(getRandonNumber(min,max));
    }
}