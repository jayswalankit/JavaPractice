import java.util.*;

public class SortHassetWithoutTreeset {
    public static void main(String[] args) {
        Set<Integer>adding=new HashSet<>();
        adding.add(1);
        adding.add(3);
        adding.add(5);
        adding.add(2);

        List<Integer>list=new LinkedList<>(adding);
        Collections.sort(list);
        System.out.println(list);


    }
}
