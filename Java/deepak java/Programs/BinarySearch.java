//Binary search of Strings   program from String array
class BinarySearch{

public static void main(String[]args){

int a[]={10,20,33,45,50,54,59,62,65};

int srch=45;
int li=0;
int hi=a.length-1;
int mi=(li+hi)/2;

while(li<=hi){

if(a[mi]==srch){

System.out.println("number searched at " +mi+"index");
break;

}

else if(a[mi]<srch){

li=mi+1;

}
else
{
hi=mi-1;
}

mi=(li+hi)/2;

}
if(li>hi){

System.out.println("Not found");
}







}

}