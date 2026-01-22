public class UpperLower {

    public static void main(String[] args) {
        String s1= "Java Is Fun ";


        System.out.println( toToggle(s1));

    }
    public static String  toToggle(String s2){
        StringBuilder sb= new StringBuilder();
        for (int i=0;i<s2.length();i++){
            char ch= s2.charAt(i);
            if(Character.isLowerCase(ch)){
                sb.append(Character.toUpperCase(ch));
            } else if (Character.isUpperCase(ch)) {
                sb.append(Character.toLowerCase(ch));

            }else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}
