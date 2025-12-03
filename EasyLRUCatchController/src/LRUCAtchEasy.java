import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCAtchEasy {
    private int size;
    private LinkedHashMap hashMap;

    public LRUCAtchEasy(int size){
    this.size=size;
    hashMap=new LinkedHashMap(size,0.75f,true){
        @Override
        protected  boolean removeEldestEntry(java.util.Map.Entry eldest){
            return size()>size;
        }
    };

    }



    public void put(int i, int i1) {
        hashMap.put(i, i1);
    }

    public Integer get(int i) {
        return (Integer) hashMap.get(i);
    }

    public void display() {
        System.out.println(hashMap);
    }

}
