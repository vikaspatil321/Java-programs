//java program to convert char into numeric value 

class IntToChar {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int a = 80;
        int b =81;
        int c = 1;
        int d = 13;
        int e = 9;
        
    
        //Using typecasting
        
       char ch1 =(char)a;
       char ch2 =(char)b;
       System.out.println(ch1);
        System.out.println(ch2);
        
        //int to char by using forDigit()
        //for 0-10, radix value is 10. for 0-15, radix value is 16
        char ch3 = Character.forDigit(c,10);
        char ch4 = Character.forDigit(d,16);
        System.out.println(ch3);
        System.out.println(ch4);
        
        //convert int into char by adding char 0
        char ch5 = (char)(c+'0');
        char ch6 = (char)(e+'0');
         System.out.println(ch5);
        System.out.println(ch6);
        
    }
}