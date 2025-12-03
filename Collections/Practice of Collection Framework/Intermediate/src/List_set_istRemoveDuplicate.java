import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class List_set_istRemoveDuplicate {
    public static void main(String[] args) {
        List<Integer>list=new ArrayList<>();
        list.add(1);
        list.add(5);
        list.add(3);
        list.add(3);
        list.add(2);
        Set<Integer>sets=new HashSet<>(list);
        List<Integer>lists=new ArrayList<>(sets);
        System.out.println(lists);
    }


}
