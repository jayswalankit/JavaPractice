import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class FrequencyCharacter {
    public static void main(String[] args) {
        String name="Ankitankitn";
        Map<Integer,Character>studentId=new HashMap<>();
        for (char ch : name.toCharArray()) {
            int count = 0;
            // Count occurrences of this character
            for (char c : name.toCharArray()) {
                if (c == ch) {
                    count++;
                }
            }
            // Put frequency as key, character as value
            studentId.put(count, ch);
        }


        for (Map.Entry<Integer,Character> entry : studentId.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

    }
}
