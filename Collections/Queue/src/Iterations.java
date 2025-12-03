import java.util.LinkedList;
import java.util.Queue;

public class Iterations {
    public static void main(String[] args) {
        Queue<Integer>queue=new LinkedList<>();
        queue.add(13);
        queue.add(120);
        queue.add(16);
        queue.add(17);

        System.out.println(queue.peek());
    }
}
