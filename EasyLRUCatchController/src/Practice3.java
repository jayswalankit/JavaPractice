import java.util.LinkedHashMap;

public class Practice3 {
    int capacity;
    LinkedHashMap hashMap;

    public Practice3(int size) {
        this.capacity = size;
        hashMap=new LinkedHashMap(capacity,0.75f,true){
             @Override
            protected boolean removeEldestEntry(java.util.Map.Entry eldest){
                 return size()>capacity;
             }
        };

    }

    public void put(int i,int i1) {
        hashMap.put(i,i1);
    }

    public void display(){
        System.out.println(hashMap);
    }
}
