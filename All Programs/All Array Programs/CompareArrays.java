//java program to compare arrays 
class CompareArrays {
    public static boolean eq(int[]a, int[]b){
        
        if(a.length!=b.length){
                System.out.println("array length is not same");
            	
            return false;
        }
            
            for(int i=0;i<a.length;i++){
                if(a[i]!=b[i]){
                     System.out.println("array elements are not same");
                    return false;
                }
            }
            System.out.println("array elements are same");
            
        return true;
    }
    
   
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int a[] = {3,1,4,1,5};
        int b[] ={3,1,4,1};
        int c[] ={3,1,4,1,6};
        int d[] ={3,1,4,1,5};
       
      System.out.println(eq(a,b));
       System.out.println(eq(a,c));
        System.out.println(eq(a,d));
}
}