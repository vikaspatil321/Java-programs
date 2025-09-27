//write program to print only special characters from string

class PrintSpecialCharacter {
    public static void main(String[] args) {
     String str="Au&to$ma#tion Tes*ti$#ng";

   String s2=  str.replaceAll("[a-zA-Z0-9]","");
System.out.println(s2);
         
}          
     
}