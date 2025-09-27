///How remove  element from  Array

class DeleteElement{

public static void main(String[]args){

int a[]={10,20,30,40,40,50};

int delElement=30;

int count=0;

for(int i=0;i<a.length;i++){


if(delElement==a[i]){

for(int j=i;j<a.length-1;i++){

a[j]=a[j+1];

}
count=count+1;
break;
}
}

if(count==0){
System.out.println("Not fount");
}

else{

System.out.println("element deleted");
for(int i=0;i<a.length-1;i++){
System.out.println(a[i]+ "");
}
}
}
}