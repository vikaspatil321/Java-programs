//Java program to change case of alteranate of odd ocurrance  
class ChangeCharCaseByAltrOddOcc {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        
        String s = "india is my country in";
        char target = 'i';
        int occurance = 0;
        StringBuilder str = new StringBuilder();
        
        for(int i=0;i<s.length();i++){
          char current = s.charAt(i);
            if(current == target ){
              occurance++;
              System.out.println(occurance);
              if(occurance%2  == 1){
                 str.append(Character.toUpperCase(current)); 
                 
              }else{
                   str.append(current);
              }
            }  
            else{
                str.append(current);
            }
        
        
       
    }  
    
     System.out.println(str);
    }
}