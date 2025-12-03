import java.util.*;

public class SortingTreeMap {
    public static void main(String[] args) {
        Map<Integer,Integer> treeMap=new TreeMap<>();
        treeMap.put(1,1);
        treeMap.put(3,6);
        treeMap.put(4,9);
        treeMap.put(2,5);
        treeMap.put(6,2);

        System.out.println(treeMap);

        List<Map.Entry<Integer,Integer>>list=new ArrayList<>(treeMap.entrySet());
        Collections.sort(list,Map.Entry.comparingByValue());
        System.out.println(list);

    }
}
