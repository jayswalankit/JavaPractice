import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class repetedFromListfromSet {

    public static void main(String[] args) {
        List<Integer>list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);

        Set<Integer> sets=new HashSet<>();
        Set<Integer>duplicate=new HashSet<>();

        for(Integer find:list){
           if(!sets.add(find)){
               duplicate.add(find);
           }
        }
        System.out.println(list);
        System.out.println(duplicate);
    }
}
