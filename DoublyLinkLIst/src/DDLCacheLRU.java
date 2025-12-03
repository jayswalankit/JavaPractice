import java.util.HashMap;
import java.util.Map;

public class DDLCacheLRU {
    private int size;
    private Map<Integer, Node> hashMap;
    private Node head, tail;

    public DDLCacheLRU(int size) {
        this.size = size;
        hashMap = new HashMap<>();
        head = new Node(0, 0);
        tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insert(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    public void get(int key) {
        if (hashMap.containsKey(key)) {
            Node node = hashMap.get(key);
            remove(node);
            insert(node);
        }

    }


    public void put(int key, int value) {
        if (hashMap.containsKey(key)) {
            remove(hashMap.get(key));
        }
        Node node = new Node(key, value);
        insert(node);
        hashMap.put(key, node);

        if (hashMap.size() > size) {
            Node lru = tail.prev;
            remove(lru);
            hashMap.remove(lru.key);
        }
    }

    public void printCache() {
        Node curr = head.next;
        while (curr != tail) {
            System.out.print(curr.key + "," + curr.value + " ");
            curr = curr.next;
        }
        System.out.println();
    }




}
