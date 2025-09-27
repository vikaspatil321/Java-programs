//java program to compare two strings 
class CompareTwoStrings {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        String s1 = "vikas";
        String s2 = "vikas";
        boolean value = s1.equals(s2);
        System.out.println(value);
        if(value == true){
            System.out.println(s1+" and "+s2+ " are equals");
        }else{
            System.out.println(s1+" and "+s2+ " are not equals");
        }
    }
}