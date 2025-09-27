//Find out max value from array 

class MaxValue{

public static void main(String[]args){

int a[]={10,20,33,45,50,54,59,62,65,100};


int max=a[0];

for(int i=0;i<a.length;i++){

if(max<a[i]){

max=a[i];
}
}
System.out.println("max value is " +max);

}
}