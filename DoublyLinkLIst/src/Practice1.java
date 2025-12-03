import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class Practice1 {
   private int size;
   private  Map<Integer,Node>hashMap;
   private Node head,tail;

    public Practice1(int size) {
        this.size = size;
        hashMap=new HashMap<>(size);
      head=new Node(0,0);
      tail=new Node(0,0);
      head.next=tail;
      tail.prev=head;
    }

    private void remove(Node node){
      head.prev.next=node.next;
      tail.next.prev=node.prev;

    }


    private void insert(Node node){
        node.next=head.next;
        node.prev=head;
        head.prev
    }
}
