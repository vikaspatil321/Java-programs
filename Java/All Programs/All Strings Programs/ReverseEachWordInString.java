//Java Program to reverse each words in string 

class ReverseEachWordInString {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        String s="Java Programming";
        String RevString=" ";
        String[] str= s.split(" ");
        
        //iterate words in string and store in word string
        for(int i=0;i<str.length;i++){
            String word=str[i];
            String revWord="";
            //iterate each words in string  and assign to rev word
           for(int j=word.length()-1;j>=0;j--){
               revWord= revWord+word.charAt(j);
           }
           
           //add reverse word into rev string
           RevString=RevString+revWord+" ";
        }
       System.out.println(RevString) ;
    }
}