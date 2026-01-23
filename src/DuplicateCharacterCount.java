import java.util.HashMap;
import java.util.Map;

public class DuplicateCharacterCount {
    public static void main(String[] args) {
        String s="Programming";
        countDuplicate(s);
    }
    public static void countDuplicate(String s){

        Map<Character, Integer> map= new HashMap<>();
        for (char ch:s.toCharArray()){
            if(ch!=' '){
                map.put(ch,map.getOrDefault(ch,0)+1);
            }
        }
        for (Map.Entry<Character,Integer> entry: map.entrySet()){
            if(entry.getValue()>0){
                System.out.println(entry.getKey() + "->" + entry.getValue());
            }
        }

    }
}
