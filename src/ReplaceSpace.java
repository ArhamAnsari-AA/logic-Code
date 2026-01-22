import java.security.SecureRandom;

public class ReplaceSpace {
    public static void main(String[] args) {
        String s="java is robust language";
        spaceReplace(s);
    }
    public static  void spaceReplace(String s){
        char ch= '_';
        String result= s.replace(' ',ch);
        System.out.println(result);
    }
}
