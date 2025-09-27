///How remove duplicate elements from sorted array amd unsorted array-used method

import java.util.*;
class DuplicacyElement3{

public static void main(String[]args){

int a[]={10,20,30,40,40,50,50,10};

HashSet<Integer> hs=new HashSet<Integer>();

for(int i=0;i<a.length;i++){
hs.add(a[i]);

}

for(int n:hs){
System.out.println(n+" ");
}
}
}