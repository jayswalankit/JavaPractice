import java.util.HashMap;
import java.util.LinkedList;

public class Practice2 {
    int size;
    LinkedList<KVPair>list;
    HashMap<Integer,Integer> hashMap;

    public Practice2(int size) {
        this.size = size;
        this.list=new LinkedList<>();
        hashMap=new HashMap<>(size);
    }

    public void put(int i, int i1) {
        if(hashMap.containsKey(i)){
            list.removeIf(kvPair -> kvPair.key==i);
            hashMap.remove(i);
            list.addLast(new KVPair(i,i1));
            hashMap.put(i,i1);
        }
        else if(hashMap.size()>=size){
            KVPair kvPair=list.removeFirst();
            hashMap.remove(kvPair.key);
        }

        list.addLast(new KVPair(i,i1));
        hashMap.put(i,i1);

    }

    public void display(){
        System.out.println(hashMap);
    }
}
