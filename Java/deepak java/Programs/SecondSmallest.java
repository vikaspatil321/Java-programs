//Find out second Smallest element from array- 1st way, it is taking too much time

class SecondSmallest{

public static void main(String[]args){

int a[]={10,20,33,45,50,54,59,62,65};


int temp;

for(int i=0;i<a.length;i++){

for(int j=i+1;j<a.length; j++){

if(a[i]>a[j]){

temp=a[i];
a[i]=a[j];
a[j]=temp;

}

}

}


System.out.println("second Smallest number  is" +a[1]);




}
}