//Program to remove duplicate element in  sort array 

class RemoveElement2 {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        //main array
        int a[] ={1,2,2,3,3,4,5,6,7,8,};
        //temprary array of same length
        int temp[] =new int[a.length];
        int j=0;
        System.out.println(temp.length);
        for(int i=0;i<a.length-1;i++){
            //compare first index element with next element , if not then add into temp array
            if(a[i]!=a[i+1]){
                temp[j]=a[i];
                j++;
            }
        }
        //end element added in last index of temp array, if not same
        temp[j]=a[a.length-1];
        for(int i=0;i<temp.length;i++){
            System.out.println(temp[i]);
        }
        
    }
}