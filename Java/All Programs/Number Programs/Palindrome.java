//program to check palindrome number

public class Palindrome   
{  
public static void main(String[] args)   
{  
int number = 121, reverse = 0;  
int tempNumber = number;
while(number!=0){
int reminder = number%10;
reverse = reverse*10+reminder;
number = number/10;
}

System.out.println(reverse);
if(tempNumber==reverse){
System.out.println("number is palindrome ");
}
else{
  System.out.println("number is not palindrome ");  
}
}
}