//Convert char to String

class CharToString1{
    public static void main(String[]args){
        char ch = 'c';
       String s = String.valueOf(ch);
       System.out.println("string is "+s);
       String s2 = Character.toString(ch);
       System.out.println("string is "+s2);
    }
}