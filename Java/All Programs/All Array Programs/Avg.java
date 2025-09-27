//Java program to find avg

class Avg {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        double [] aa = {2,3,4,5,6,7.6};
        double sum=0;
        
        for(double a: aa){
            sum+=a;
        }
        System.out.println(aa.length);
         System.out.println(sum);
        double avg = sum/aa.length;
        System.out.println(avg);
        
    }
}