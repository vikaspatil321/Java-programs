//Java program find out D3S2H1P2D2 from DDDSSHPPDD
class ImportStr {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
         String input = "DDDSSHPPDD";
         int count=1;
         StringBuilder sb = new StringBuilder();
         for(int i =1;i<input.length();i++){
             
             if(input.charAt(i) == input.charAt(i-1)){
                 count++;
             }
             
             else{
                 sb.append(input.charAt(i-1)).append(count);
                 count=1;   //reset count
             }
         }
         //add ;last character with count 
         sb.append(input.charAt(input.length()-1)).append(count);
         System.out.println(sb);
    }
}