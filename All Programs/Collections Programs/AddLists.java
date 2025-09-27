import java.util.*;
//import org.apache.commons.collections.ListUtils;
import java.util.stream.*;

class AddLists {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        ArrayList<String> list1 = new ArrayList<String>();
        list1.add("one");
        
        ArrayList<String> list2 = new ArrayList<String>();
        list2.add("two");
        
        ArrayList<String> combineList = new ArrayList<String>();
        
        //Combine list using AddAll Method
        
        combineList.addAll(list1);
        combineList.addAll(list2);
        
        System.out.println("first list is " +list1);
        System.out.println("second list is " +list2);
        System.out.println("combine list is " +combineList);
        
        //Join Two Lists using union()
       // ArrayList<String> joined = ListUtils.union(list1,list2);
       // System.out.println(joined);
       
       //Add lists using Stream
        
        List<String> addList = Stream.concat(list1.stream(),list2.stream()).collect(Collectors.toList());
        System.out.println(addList);
        
        
        
    }
}