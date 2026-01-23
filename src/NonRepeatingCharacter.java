import java.util.HashMap;
import java.util.Map;

public class NonRepeatingCharacter {
    public static void main(String[] args) {
        String s="Programming";
        uniqeChar(s);
    }
    public static void uniqeChar(String s){
        Map<Character,Integer> map= new HashMap<>();
        for(char ch : s.toCharArray()){
            if (ch!=' '){
                map.put(ch, map.getOrDefault(ch ,0)+1);
            }
        }for(Map.Entry<Character,Integer> entry: map.entrySet()){
            if(entry.getValue()==1){
                System.out.println(entry.getKey() +" ->" + entry.getValue());
            }

        }
    }
}
