//java program identify case of characters in string and if lowercase convert into uppercase, if uppercase convert into lowsercase
class ChangeCase2 {
  
         public static void main(String[] args) {
              String str = "VikAs PaTiL";
              String str2 ="";
              
              for(int i=0;i<str.length();i++){
                  
                  char ch = str.charAt(i);
                 // System.out.println(ch);
                  System.out.println(Character.isUpperCase(ch));
                  
                  
                  if(Character.isUpperCase(ch)){
                    char chr2  = Character.toLowerCase(ch);
                     System.out.println(chr2);
                      str2 =str2+chr2;
                  }else{
                      char chr3 = Character.toUpperCase(ch);
                       
                       str2 =str2+chr3;
                  }
              }
              System.out.println(str2);
       
        
    
}
}