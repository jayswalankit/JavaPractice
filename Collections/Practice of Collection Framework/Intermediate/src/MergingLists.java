import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MergingLists {
    public static void main(String[] args) {
        List<Integer>list1=new ArrayList<>();
        list1.add(1);
        list1.add(2);

        List<Integer>list2=new ArrayList<>();
        list2.add(3);
        list2.add(4);
//        list2.addAll(list1);
//        System.out.println(list2);
        List<Integer>list3=new ArrayList<>();
        for(int i=0;i<list1.size();i++){
            list3.add(list1.get(i));
        }

        for(int i=0;i<list2.size();i++){
            list3.add(list2.get(i));
        }

        System.out.println(list3);

    }
}
