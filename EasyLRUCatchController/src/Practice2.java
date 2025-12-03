import java.util.LinkedHashMap;
import java.util.Map;

public class Practice2 {
    int capacity;
   LinkedHashMap hash;

    public Practice2(int capacity) {
        this.capacity=capacity;
        hash=new LinkedHashMap(capacity, 0.75f,true){
          @Override
          protected  boolean  removeEldestEntry(java.util.Map.Entry eldest){
              return size()>capacity;
          }
        };
    }

    public void put(int q,int q1) {
        hash.put(q,q1);
    }

    public Integer get(int i){
        return (Integer) hash.get(i);
    }

    public void display(){
        System.out.println(hash);
    }
}
