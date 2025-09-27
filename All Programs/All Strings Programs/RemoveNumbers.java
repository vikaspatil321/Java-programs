//write program to remove numbers from string and print only string

class RemoveNumbers {
    public static void main(String[] args) {
     String str="Au3to6ma9tion Tes2ti68ng";
     String s2= str.replaceAll("[^a-zA-z]","");
     System.out.println(s2);
         
}          
     
}