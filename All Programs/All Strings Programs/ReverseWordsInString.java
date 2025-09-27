//Java Program to reverse words in String

class ReverseWordsInString {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        
        String str="My name is vikas";
        
        //store words of string in array
        
        String[]aa=str.split(" ");
        
        System.out.println("prints original  words string");
        for(int i=0;i<aa.length;i++){
            System.out.println(aa[i]);
        }
        System.out.println("prints  reverse words string");
        for(int i=aa.length-1;i>=0;i--){
            System.out.println(aa[i]);
        }
    }
}