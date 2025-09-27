//Find out second Smallest element from array- 2nd way, it is fast

class SecondSmallest2{

public static void main(String[]args){

int a[]={10,20,33,45,50,54,59,62,65};

int largrest =Integer.MIN_VALUE;

int secondLargest=Integer.MIN_VALUE;

for(int i=0;i<a.length;i++){

if(a[i]>largest){

secondLargest=largrest;
largrest=a[i];


}
else if(a[i]>secondLargest&&a[i]!=largest){
secondLargest=a[i];

}
}

if(secondLargest==Integer.MIN_VALUE){
System.out.println("not found");
}

else{
System.out.println("secondLargest number is " +secondLargest);

}

}
}