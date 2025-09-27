//Linear search of integers  program from integer array
class LinearSearch{

public static void main(String[]args){

int a[]={5,1,4,5,7,2};


int item=1;
int temp=0;

for(int i=0;i<a.length;i++){

if(a[i]==item){
temp=temp+1;

System.out.println("item searched at" +i+ "index");

}


}

if(temp==0)
{

System.out.println("integer not found");
}




}

}