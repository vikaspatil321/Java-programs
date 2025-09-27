//Find out kth largest element from array- 
class KthLargestElement{

public static void main(String[]args){

int a[]={10,20,33,45,50,54,59,62,65};


int k=4;

for(int i=0;i<a.length-1;i++){

for(int j=i+1;j<a.length;j++){

if(a[i]<a[j]){

int temp=a[i];
a[i]=a[j];
a[j]=temp;

}

}
if(i==k-1){
System.out.println("kth value is" +a[i]);

}

}
}
}