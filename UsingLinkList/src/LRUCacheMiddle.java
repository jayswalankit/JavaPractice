import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

public class LRUCacheMiddle {
    int size;
    LinkedList<KVPair>list;
    Map<Integer,Integer>hashmap;

    public LRUCacheMiddle(int size) {
        this.size = size;
        this.list = new LinkedList<>();
        hashmap=new HashMap<>(size);
    }

    public void put(int i,int i1){
        if(hashmap.size()>=size){
            if(hashmap.containsKey(i)){
                list.removeIf(kvPair->kvPair.key==i);
                hashmap.remove(i);
                list.removeIf(kvPair->kvPair.key==i);

            }else{
                KVPair kvpair=list.removeFirst();
                hashmap.remove(kvpair.key);
            }
        }
        list.removeIf(kvPair -> kvPair.key == i);
        list.addLast(new KVPair(i, i1));
        hashmap.put(i, i1);
    }
    public void display() {
        System.out.println(hashmap);
    }

    public int sizeOfMap() {
        return hashmap.size();
    }
}
