import java.util.Comparator;
import java.util.Queue;

public class PriorityQueue {

    public static void main(String[] args) {
        Queue<Integer>queue=new java.util.PriorityQueue<>(Comparator.reverseOrder());


        queue.add(20);
        queue.add(10);
        queue.add(15);
        queue.add(25);
        System.out.println(queue);

    }
}
