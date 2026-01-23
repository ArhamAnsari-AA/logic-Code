public class ReverseStringWordByWord  {

    public static void main(String[] args) {
        String s= "I Love Programming";
        System.out.println( reverse(s));
    }
    public static String reverse(String s) {

        String result=" ";String word=" ";
        for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);
            if (ch != ' '){
                word=ch+word;

            }else{
                result=result+word;
                word=" ";
            }

        }
        result=result+word;
return result;
    }
}
