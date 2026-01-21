public class Consonent {

    public static void main(String[] args) {

        String input="Hello, World! Welcome to Java... Are you ready?";
         countConsonent(input);
    }
    public static void countConsonent(String input){
        int count=0;
        for(int i=0;i<input.length();i++) {
            char ch=input.charAt(i);
            if((ch>='A'&&ch<='Z' ) || (ch>='a' && ch<'z')) {
                if (!(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'
                        || ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')) {
                    count++;
                }
            }


        }
        System.out.println("The Consonent are "+ count);
    }
}
