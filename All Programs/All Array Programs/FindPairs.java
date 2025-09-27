//Find all pairs of elements whose sum is equal to given number?

class FindPairs {
    
    public void verify(int[]aa, int sum){
        for(int i=0;i<aa.length;i++){
            
            for(int j=i+1;j<aa.length;j++){
                if(aa[i]+aa[j] == sum){
                    System.out.println("("+aa[i]+","+aa[j]+")");
                }
            }
        }
        
    }
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int[]aa = {2,4,6,7,8,9,5,12};
        int sum = 17;
        FindPairs m = new FindPairs();
        
        m.verify(aa,sum);
    }
}