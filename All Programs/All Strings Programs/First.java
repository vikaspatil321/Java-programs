//write program to find out numbers and sum of numbers 
class HelloWorld {
    public static void main(String[] args) {
     String str="ddsjd3ff9fvfmv2ffdf5";
       int sum=0;
      for(int i=0;i<str.length();i++){
          
         
          char ch = str.charAt(i);
          
          if(Character.isDigit(ch)){
              sum +=Integer.parseInt(""+ch);
          }
          
      }
      System.out.println(sum);
    }
}