//Linear search of Strings   program from String array
class LinearSearchString{

public static void main(String[]args){

String a[]={"vikas","harshada","abhijeet","dnyanada"};


String item="dnyanada";
int temp=0;

for(int i=0;i<a.length;i++){

if(a[i].equals(item)){
temp=temp+1;

System.out.println("item searched at" +i+ "index");

}


}

if(temp==0)
{

System.out.println(" not found");
}



}

}