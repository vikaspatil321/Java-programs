//Java program to print element in below formatVikas
//R
//AR
//MAR
//AMAR
class PrintElements3 {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        
        String s = "AMAR";
        for(int i=s.length()-1;i>=0;i--){
            System.out.println(s.substring(i));
        }
    }
}