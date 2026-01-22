public class ReplaceSpace1 {
    public static void main(String[] args) {
        String s="java is robust language";
        System.out.println(spaceReplace(s));
    }
    public static  String  spaceReplace(String s) {
        char ch = '_';
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ') {
                sb.append(ch);

            } else {
                sb.append(s.charAt(i));
            }
        }

return sb.toString();
    }
}
