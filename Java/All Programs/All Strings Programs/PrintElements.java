//Java program to print element in below format
//Vikas
//Vika
//Vik
//Vi
//V
class PrintElements {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        
        String s = "Vikas";
        for(int i=s.length();i>=0;i--){
            System.out.println(s.substring(0,i));
        }
    }
}