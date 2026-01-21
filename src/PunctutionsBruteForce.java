public class PunctutionsBruteForce extends Punctuations{
    public static void main(String[] args) {
        String input="Hello, World! Welcome to Java... Are you ready?";

        countPunctuation(input);
    }

    public static  void countPunctuation(String input){
        int count=0;
        for(int i=0;i<input.length();i++){
            char ch=input.charAt(i);
            if(!Character.isLetterOrDigit(ch) && !Character.isWhitespace(ch)){
                count++;

            }

        }
        System.out.println("The Punctuation is " + count);
    }
}
