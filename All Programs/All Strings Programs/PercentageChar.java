// Java program to find percentage of upper ,lower,numbers, special characters

class PercentageChar {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int lowerCount = 0;
        int upperCount = 0;
        int digitCount = 0;
        int specialCount = 0;
        
        String s = "Iam3Livin9G&$Ind3&";
        int l = s.length();
        
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            
            if(Character.isLowerCase(ch)){
             lowerCount++;   
            }else if(Character.isUpperCase(ch)){
               upperCount++; 
            }else if(Character.isDigit(ch)){
              digitCount++;  
            }else{
               specialCount++; 
            }
        }
         System.out.println(l);
        System.out.println(lowerCount);
    double lowerCountPer =(lowerCount*100.0)/ l;
    double upperCountPer =(upperCount*100.0)/ l;
    double digitCountPer =(digitCount*100.0)/ l;
    double specialCountPer =(specialCount*100.0)/ l;
    System.out.println("Percentage of LowerCase"+lowerCountPer);
    System.out.println("Percentage of upperCount"+upperCountPer);
    System.out.println("Percentage of digitCount"+digitCountPer);
    System.out.println("Percentage of specialCount"+specialCountPer);
        
    }
}