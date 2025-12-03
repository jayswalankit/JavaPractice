import java.util.LinkedHashMap;
import java.util.Map;

public class practice4 {
    int size;
    Map<Integer,Integer>four=new LinkedHashMap<>();

    public practice4(int size) {
        this.size = size;
        four=new LinkedHashMap<>(size,0.75f,true){
            @Override
            protected boolean removeEldestEntry(java.util.Map.Entry eldest){
               return size()>size;
            }
        };

    }

    public void put(int i,int i1){
        four.put(i,i1);
    }

    public void display(){
        System.out.println(four);
    }
}
