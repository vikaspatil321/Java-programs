//Insertion  sort of integers  program for array
class Twelve{

public static void main(String[]args){

int a[]={5,1,4,5,7,2};

int temp,j;
for(int i=1;i<a.length;i++){

 temp=a[i];
  j=i;

while(j>0&&a[j-1]>temp){

a[j]=a[j-1];
j=j-1;


}

a[j]=temp;

}

for(int i=0;i<a.length;i++){

System.out.println(a[i]+ " ");
}



}

}