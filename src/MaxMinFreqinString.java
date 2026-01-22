public class MaxMinFreqinString {

    public static void main(String[] args) {
        String s = "Java Is Object Oriented Language";
        findMaxMin(s);
    }

    public static void findMaxMin(String s) {
        int[] freq = new int[256];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;

        }

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        char maxChar = ' ';
        char minChar = ' ';

        for (int i = 0; i < s.length(); i++) {

            if(s.charAt(i)==' ')continue;

            if (freq[s.charAt(i)] > max) {
                max = freq[s.charAt(i)];
                maxChar=s.charAt(i);
            }else if (freq[s.charAt(i)]<min){
                min=freq[s.charAt(i)];
                minChar=s.charAt(i);

            }
        }
        System.out.println("Maximum charater is " + maxChar + " and Frequence is " + max );
        System.out.println("Minnimum character is " + minChar + "and Frequence is " + min);
    }
}