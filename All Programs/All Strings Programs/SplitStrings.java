//java program to split string and print one by one
class SplitStrings {
  
         public static void main(String[] args) {
              String str = "11/05/2024";
        String arr[] = str.split("/");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
             
        }
        
    
}
}