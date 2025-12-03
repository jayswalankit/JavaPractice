import java.util.*;

public class Six {
    int size;
    List<KVPair>list;
    Map<Integer,Integer>linkedMap;

    public Six(int size) {
        this.size = size;
        list=new LinkedList<>();
        linkedMap=new HashMap<>(size);
    }
    public void put(int key,int value){
        if(linkedMap.containsKey(key)){
            list.removeIf( kvpair->kvpair.key==key);
            linkedMap.remove(key,value);

            list.addLast(new KVPair(key,value));
            linkedMap.put(key,value);
        }
        else if(linkedMap.size()>=size){
         KVPair kvPair= list.removeFirst();
         linkedMap.remove(kvPair.key);
        }
        list.addLast(new KVPair(key,value));
        linkedMap.put(key,value);
    }

    public void display() {
        System.out.println(linkedMap);
    }
}
