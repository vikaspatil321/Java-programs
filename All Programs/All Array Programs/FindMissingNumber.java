//Find the missing number in an array?

class FindMissingNumber {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int num = 9;
        int aa[] = {1,2,3,4,5,7,8,9};
        int exp_sum = num*(num+1)/2;
        int actual_sum = 0;
        for(int i=0;i<aa.length;i++){
           actual_sum+= aa[i]; 
        }
        
        System.out.println(exp_sum-actual_sum);
        
    }
}