//java program find words wgich has exactly 2 digits
import java.util.regex.*;
class ExactTwoDigit {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        
        String [] aa = {"1vik2as","patil","har4sha9da","bhosale"};
        
        for(int i=0;i<aa.length;i++){
            int count = 0;
            String str = aa[i];
            
            for(int j=0;j<str.length();j++){
                
                char ch = str.charAt(j);
              
                if(Character.isDigit(ch)){
                    count++;
                }
            }
           
            if(count==2){
            System.out.println("words name with exactly 2 digits " +str);
        }

        System.out.println("2nd way");
        
        Pattern pattern = Pattern.compile("\\D*(\\d\\D*){2}\\d*");
        Matcher matcher = pattern.matcher(str);
        if(matcher.matches() ==true){
            System.out.println(str);
        }
    }
}
}