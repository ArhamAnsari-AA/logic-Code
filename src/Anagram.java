import java.util.Arrays;

public class Anagram {

    public static void main(String[] args) {
        String s1="listen";
        String s2="silent";
        checkAnagram(s1,s2);
    }
    public static void checkAnagram(String s1, String s2){
        if(s1.length()!=s2.length()){
            System.out.println("Not Anagram");
        }

        char[] a1=s1.toCharArray();
        char[] a2=s2.toCharArray();

        Arrays.sort(a1);
        Arrays.sort(a2);

        if(Arrays.equals(a1,a2)){
            System.out.println("String is Anagram");
        }else{
            System.out.println("Not Anagram");
        }


    }
}
