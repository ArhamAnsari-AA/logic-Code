public class DigtOrNot {
    public static void main(String[] args) {
        String s="1234";
        System.out.println(isDigit(s));
    }

public static  boolean isDigit(String s){

        for(int i=0;i<s.length()-1;i++){
            if(s==null || s.isEmpty())return false;
            else if(!Character.isDigit(s.charAt(i)))return  false;
        }
        return true;
}






}

