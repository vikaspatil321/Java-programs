//Java program to find occurances count. ouccurances index of characters
import java.util.*;


class CharacterOccurrencesWithGetOrDefaultWithIndexesWithCount  {
    public static void main(String[] args) {
        String s = "fdsgggfdf";

        HashMap<Character, List<Integer>> map = new HashMap<>();
        
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
    List<Integer> indexes = map.getOrDefault(ch,new ArrayList<>());
            indexes.add(i);
            map.put(ch,indexes);
            
        }
        
        
        for(Character c: map.keySet()){
           // System.out.println(c);
            List<Integer> list = map.get(c);
            int count = list.size();
          //  System.out.println(list.size());
            System.out.println("count is " +count+ "for character "+c+" and occurances on indexes "+list);
        }

    }
}
