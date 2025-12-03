import java.util.*;

public class sortHashMap {
    public static void main(String[] args) {
        Map<Integer,Integer>hashmap=new HashMap<>();
        hashmap.put(1,1);
        hashmap.put(3,6);
        hashmap.put(4,9);
        hashmap.put(2,5);
        hashmap.put(6,2);

//        List<Map.Entry<Integer,Integer>>list=new ArrayList<>(hashmap.entrySet());
//       Collections.sort(list,Map.Entry.comparingByKey());
//        System.out.println(list);

        List<Map.Entry<Integer,Integer>>obj=new ArrayList<>(hashmap.entrySet());
        Collections.sort(obj,Map.Entry.comparingByValue());
        System.out.println(obj);
    }


}
