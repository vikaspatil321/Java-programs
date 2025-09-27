//program to check Armstrong number

public class Armstrong   
{  
public static void main(String[] args)   
{  
int number = 153, reviseNumber = 0; 

int temp = number;

while(number>0){
    int reminder =number%10;
    reviseNumber = reviseNumber+(int)Math.pow(reminder,3);
    number = number/10;
}

System.out.println(reviseNumber);
if(temp==reviseNumber){
    System.out.println("number is palendrome number");
}
else{
    System.out.println("number is not palendrome number");
}

}
}