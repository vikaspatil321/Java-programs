//Java program to change case 2nd occurence of specific character 
class ChangeSpecificCharacterByOccurance {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        
        String s = "india is my country";
        char target = 'i';
        int occurance = 0;
        StringBuilder str = new StringBuilder();
        
        for(int i=0;i<s.length();i++){
            char current = s.charAt(i);
            
            if(current == target){
              occurance++;
              if(occurance == 2){
                 str.append(Character.toUpperCase(current)); 
              }else{
                  str.append(current);
              }
            }else{
                str.append(current);
            }
        }
        
        System.out.println(str);
        
    }
}