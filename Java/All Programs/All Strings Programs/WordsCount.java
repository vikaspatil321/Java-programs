cimport java.util.*;
class WordsCount {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        String str = "This is vikas vikas  vikas Patil";
        
        Map<String,Integer> map = new HashMap<>();
        
        String[] words = str.split(" ");
        for(String word:words){
            System.out.println(word);
            
            Integer inter = map.get(word);
             System.out.println(inter);
             
             if(inter==null){
                 map.put(word,1);
                 
             }else{
                 map.put(word,inter+1);
             }
        }
        System.out.println(map);
    }
}