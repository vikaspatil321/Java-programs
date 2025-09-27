//Convert char to String

class CharToString2 {
    public static void main(String[] args) {
       char[] ch = {'a', 'e', 'i', 'o', 'u'};
       //1st way
       String s = String.valueOf(ch);
       System.out.println(s);
       //2nd Way
       String s2 = new String(ch);
       System.out.println(s2);
       
    }
}