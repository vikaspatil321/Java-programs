//java program to convert character into integer
class CharToInteger {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        char ch = '5';
        char ch2 = 'b';
        char ch3 = '6';

        // ASCII value of characters is assigned
        int num1 = ch;
        int num2 = ch2;
        System.out.println(num1);
        System.out.println(num2);
        
        //Convert char value into numeric value
        
        int num3 = Character.getNumericValue(ch);
         int num4 = Character.getNumericValue(ch2);
         System.out.println(num3);
          System.out.println(num4);
          
         //convert char into integer

         int num5 = Integer.parseInt(String.valueOf(ch));
          System.out.println(num5);
          int num6 = Integer.parseInt(String.valueOf(ch3));
          System.out.println(num6);
         
    }
}