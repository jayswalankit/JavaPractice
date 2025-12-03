import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class SortListUsingComperator {
    public static void main(String[] args) {
        List<Integer> list=new LinkedList<>();
        list.add(1);
        list.add(2);
        list.add(5);
        list.add(8);
        list.add(3);
        list.add(4);
        list.add(6);

//      Comparator<Integer>comp=new Comparator<Integer>(){
//          @Override
//          public int compare(Integer o1,Integer o2){
//              return o1-o2;
//          }
//      };
//      Collections.sort(list,comp);
//        System.out.println(list);

        Collections.sort(list,Comparator.comparing(Integer::intValue).reversed());
        System.out.println(list);
    }
}