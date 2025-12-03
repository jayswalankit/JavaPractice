
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class ReverseLinkListUsingListIterator {
    public static void main(String[] args) {
        List<Integer> list=new LinkedList<>();
        list.add(1);
        list.add(2);
        list.add(20);
        list.add(12);
        list.add(0);

//        ListIterator<Integer>reversed= list.listIterator(list.size());
//        while(reversed.hasPrevious()){
//            Integer rev= reversed.previous();
//            System.out.println(rev);
//
//        }

//        for(int i=0, j=list.size()-1;i<j;i++,j--){
//        int tem= list.get(i);
//        list.set(i, list.get(j));
//        list.set(j,tem);
//        }
//        System.out.println(list);
//
        for(int i=0;i<list.size();i++){
            for(int j=list.size()-1;j>i;j--){
                if(list.get(i)>=list.get(j)){
                   int tem= list.get(i);
                   list.set(i, list.get(j));
                   list.set(j,tem);
                }
            }
            System.out.println(list.get(i));

        }
    }
}
