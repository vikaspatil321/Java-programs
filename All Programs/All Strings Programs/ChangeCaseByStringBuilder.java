//Java program to check case and convert into another case(like lower to upper and upper to lower)
class ChangeCaseByStringBuilder {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        
        String s = "India is My country in";
        StringBuilder str = new StringBuilder();
        
        for(int i=0;i<s.length();i++){
         char ch = s.charAt(i);
         
         if(Character.isLowerCase(ch) && ch != ' '){
           str.append(Character.toUpperCase(ch));  
         }else{
            str.append(Character.toLowerCase(ch));  
         }
        }
        
      
     System.out.println(str);
    }
}