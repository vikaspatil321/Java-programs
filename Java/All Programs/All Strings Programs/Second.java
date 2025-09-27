//write program to remove special characters from string

class HelloWorld {
    public static void main(String[] args) {
     String str="Au&to$ma#tion Tes*ti$#ng";

   String s2=  str.replaceAll("[^a-zA-Z0-9]","");
System.out.println(s2);
         
}          
     
}