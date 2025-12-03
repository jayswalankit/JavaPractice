import java.util.HashMap;
import java.util.LinkedList;

public class Practice3 {
    int size;
    LinkedList<KVPair>vallue;
    HashMap<Integer,Integer>hashMap;

    public Practice3(int size) {
        this.size = size;
        vallue=new LinkedList<>();
        hashMap=new HashMap<>(3);
    }

    public void put(int i, int i1) {
        if(hashMap.containsKey(i)){
            vallue.removeIf(kvPair -> kvPair.key==i);
            hashMap.remove(i);

            vallue.addLast(new KVPair(i,i1));
            hashMap.put(i,i1);
        }
        else if(hashMap.size()>=size){
            KVPair kvPair=vallue.removeFirst();
            hashMap.remove(kvPair.key);
        }
        vallue.addLast(new KVPair(i,i1));
        hashMap.put(i,i1);
    }

    public void display(){
        System.out.println(hashMap);
    }
}
