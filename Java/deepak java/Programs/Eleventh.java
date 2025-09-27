//Selection sort of integers  program for array
class Eleventh{

public static void main(String[]args){


int min, temp=0;
int a[]={18,52,9,18,6,62};

for(int i=0;i<a.length;i++){

min=i;
for(int j=i+1;j<a.length;j++){


if(a[j]<a[min]){

min=j;

}


}

temp=a[i];
a[i]=a[min];
a[min]=temp;


}

for(int i=0;i<a.length;i++){

System.out.println(a[i]+ " ");
}



}

}