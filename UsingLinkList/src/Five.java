import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Five {
   int size;
   LinkedList<KVPair>list;
   Map<Integer,Integer>hashmap;

    public Five(int size) {
        this.size = size;
        list=new LinkedList<>();
        hashmap=new HashMap<>(size);
    }

    public void put(int key,int value){
        if(hashmap.containsKey(key)){
            list.removeIf(wow->wow.key==key);

            list.addLast(new KVPair(key,value));
            hashmap.put(key,value);
        }
        else if(hashmap.size()>=size){
            KVPair wow=list.removeFirst();
          hashmap.remove(wow.key);

        }
        list.addLast(new KVPair(key,value));
        hashmap.put(key,value);


    }

    public void display() {
        System.out.println(hashmap);
    }
}
