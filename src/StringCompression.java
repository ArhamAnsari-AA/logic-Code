public class StringCompression {

    public static void main(String[] args) {
        String s = "aabcccccaaa";
        System.out.println(compress(s));
    }

    public static String compress(String s) {

        if (s == null || s.length() == 0) {
            return s;
        }

        StringBuilder result = new StringBuilder();
        int count = 1;

        for (int i = 1; i < s.length(); i++) {

            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                result.append(s.charAt(i - 1)).append(count);
                count = 1;
            }
        }


        result.append(s.charAt(s.length() - 1)).append(count);

        return result.toString();
    }
}
