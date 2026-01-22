public class Palindrome {
    public static void main(String[] args) {
        String s= "madam";
        if(isPalindrome(s)){
            System.out.println("Is Palindrome");
        }else{
            System.out.println("Not Palindrome");
        }

    }
    public static boolean isPalindrome(String s){
        int start=0;int end=s.length()-1;
        while(start<end){
            if(s.charAt(start) != s.charAt(end)){
                return false;
            }
            start++;end--;
        }
        return true;
    }
}
