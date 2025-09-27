//Java Program to change specific characters from string

class ChangeSpecificCharacter {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        
        String s = "india is my country";
        char targetCharacter = 'i';
        
        StringBuilder str = new StringBuilder();
        for(int i=0;i<s.length();i++){
            
            char current = s.charAt(i);
           // System.out.println(current);
            
            if(current == targetCharacter){
            str.append(Character.toUpperCase(current));    
            }else{
                str.append(current);
            }
        }
        
        System.out.println(str);
        
    }
}