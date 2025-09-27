//Java program to find word with 2nd highest length
class SecondHighestLength {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        String s = "I love Inida and America";
        
        String[] a = s.split(" ");
        
        String fHighest = "";
        String sHighest = "";
        
       for(String word: a){
           
           if(word.length()>fHighest.length()){
              sHighest =  fHighest;
              fHighest = word;
           }else if(sHighest.length()<word.length() && !word.equals(fHighest)){
               sHighest = word;
           }
       }
        System.out.println("second highest length"+sHighest);
          System.out.println(fHighest);
        
        
        
    }
}