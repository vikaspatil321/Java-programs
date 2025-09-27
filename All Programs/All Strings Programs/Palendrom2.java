//Java Program to determine whether a given string is palindrome

public class Palendrom2  
{    
    public static void main(String[] args) {    
        String string = "madam";    
        //Stores the reverse of given string    
        String reversedStr = "";    
            
        //Iterate through the string from last and add each character to variable reversedStr    
        for(int i = string.length()-1; i >= 0; i--){    
            reversedStr = reversedStr + string.charAt(i);    
        }    
            
        System.out.println("Original string: " + string);    
        //Displays the reverse of given string    
        System.out.println("Reverse of given string: " + reversedStr);  

if(string.equalsIgnoreCase(reversedStr)){
  System.out.println("palendrom");
    }  
else{
  System.out.println(" not palendrom");
}    
}
}