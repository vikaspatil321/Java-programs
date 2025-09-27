//Find out min value from array 

class MinValue{

public static void main(String[]args){

int a[]={10,20,33,45,50,54,59,62,65};


int min=a[0];

for(int i=0;i<a.length;i++){

if(min>a[i]){

min=a[i];
}
}
System.out.println("max value is " +min);

}
}