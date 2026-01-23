import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeating {

    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println(longestSubstring(s));
    }

    public static String longestSubstring(String s) {

        if (s == null || s.length() == 0)
            return "";

        Set<Character> set = new HashSet<>();
        int left = 0, right = 0;
        int maxLen = 0, start = 0;

        while (right < s.length()) {

            if (!set.contains(s.charAt(right))) {
                set.add(s.charAt(right));

                if (right - left + 1 > maxLen) {
                    maxLen = right - left + 1;
                    start = left;
                }
                right++;
            } else {
                set.remove(s.charAt(left));
                left++;
            }
        }

        return s.substring(start, start + maxLen);
    }
}
