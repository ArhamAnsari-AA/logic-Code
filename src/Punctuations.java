public class Punctuations {
    public static void main(String[] args) {
        String input="Hello, World! Welcome to Java... Are you ready?";
        countPunctuation(input);
    }

    public static void countPunctuation(String input){

        long count= input.chars().filter(ch-> !Character.isLetterOrDigit(ch) && !Character.isWhitespace(ch)).count();

        System.out.println("The total Punctuation is " + count);
    }
}
