//how to merge two arrays

class MergeArrays{

public static void main(String[]args){

int a[]={10,20,30};
int b[]={40,50,60};


int ab=a.length;
int bc=b.length;
int cd=ab+bc;
int [] c=new int [cd];
for(int i=0;i<ab;i++){
   c[i]=a[i];

}

for(int i=0;i<bc;i++){

c[ab+i]=b[i];
}


for(int i=0;i<cd;i++){
System.out.println(c[i]);
}
}
}