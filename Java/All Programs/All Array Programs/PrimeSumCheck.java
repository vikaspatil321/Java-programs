//java program to find prime numbers from array and sum of prime numbers and check sum is equivalent of any index , if it is equivalent then print that number and print index

class PrimeSumCheck {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int arr[]={3,7,9,11,4,6,21};
        
        int sum = 0;
       
       for(int i=0;i<arr.length;i++){
            int count=0;
           System.out.println(arr[i]);
           for(int j=1;j<=arr[i];j++){
               
               if(arr[i]%j==0){
                   count++;
               }
                
           }
           System.out.println("count is"+count);
          if(count==2){
               System.out.println("prime is " +arr[i]);
               
               sum+=arr[i];
           } 
       }
       //summ of prime numbers
        System.out.println("sum is "+sum);
        
        boolean found = false;
        
        //check sum is equivalant or not 
        for(int k=0;k<arr.length;k++){
            
            if(arr[k]==sum){
            System.out.println("sum is equivalant to "+arr[k]+"for index of " +k+" ");
            found=true;
            }
        }
        
        if(!found){
            System.out.println("not found index");
        }
        
      
}

}