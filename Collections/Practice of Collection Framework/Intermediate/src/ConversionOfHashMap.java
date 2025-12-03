import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConversionOfHashMap {
    public static void main(String[] args) {
        Map<Integer,Integer>hashmap=new HashMap<>();
        hashmap.put(3,6);
        hashmap.put(4,9);
        hashmap.put(2,5);
        hashmap.put(6,2);

        List<Integer>obj=new ArrayList<>(hashmap.keySet());
        System.out.println(obj);

        List<Integer>obj2=new ArrayList<>(hashmap.values());
        System.out.println(obj2);

        List<Map.Entry<Integer,Integer>>obj3=new ArrayList<>(hashmap.entrySet());
        System.out.println(obj3);


    }
}
