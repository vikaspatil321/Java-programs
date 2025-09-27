//Java program to check if String is a number using reguler expression

class RegExp {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        String regex = "[0-9]+";
        String regex2 = "\\\\d+";
        String data = "1234455";
        String data2 = "dddsdsd";
        System.out.println(data.matches(regex));
         System.out.println(data2.matches(regex2));
    }
}