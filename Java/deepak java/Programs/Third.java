
//program for annonymus array 

class Third{


public static void main(String[]args){

Third.sum(new int[]{10,20,30});

}

static void sum(int[] no)

{

int total=0;
for(int i:no){

total=total+i;

}

System.out.println("total count is" +total);
}

}