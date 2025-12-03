import java.util.LinkedList;
import java.util.List;

public class QueueByLinkList {
    public static void main(String[] args) {
       LinkedList<Integer>list=new LinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        list.remove();
        list.poll();
        System.out.println(list);
    }

}
