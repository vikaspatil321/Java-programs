
//Java program to print element in below formatVikas
//V
//Vi
//Vik
//Vika
//Vikas
class PrintElements2 {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        
        String s = "Vikas";
        for(int i=0;i<=s.length();i++){
            System.out.println(s.substring(0,i));
        }
    }
}