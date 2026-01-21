public class VowelString {

    public static void main(String[] args) {
        String input="Hello, World! Welcome to Java... Are you ready?";
        countVowel(input);

    }
    public static void countVowel(String input){
        int count=0;
        for (int i=0;i<input.length();i++){
            char ch=input.charAt(i);
            if(ch=='A' || ch=='E'|| ch=='I' || ch=='O' || ch=='U'||
                ch=='a'|| ch=='e' || ch=='i' || ch=='o'|| ch=='u'){
                        count++;
            }

        }
        System.out.println("The Vowel count is " + count);
    }
}
