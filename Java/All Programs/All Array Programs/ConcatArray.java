//Java Program to Concatenate Two Arrays

class ConcatArray {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int[] array1 = {1, 2, 3};
        int[] array2 = {4, 5, 6};
       /* **********1st Way using arraycopy*************/
        int l1 =array1.length;
        int l2 = array2.length;
        int [] result = new int[l1+l2];
        System.arraycopy(array1,0,result,0,l1);
        System.arraycopy(array2,0,result,l1,l2);
    for(int i:result){
        System.out.println(i);
    }
       
  /****************2nd Way without using arraycopy*************/
  
  int l = l1+l2;
  int [] result2 = new int[l1+l2];
  int pos=0;
  for(int a1:array1){
      result2[pos]=a1;
      pos++;
  }
  
  System.out.println("pos value is"+pos);
  for(int a2:array2){
      result2[pos] = a2;
      pos++;
  }

  for(int b:result2){
      System.out.println(b);
  }
  
}
}