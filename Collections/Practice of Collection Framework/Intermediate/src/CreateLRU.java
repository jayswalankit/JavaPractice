import java.util.LinkedHashMap;
import java.util.Map;

public class CreateLRU {
    int size;
    Map<Integer,Integer>linkedList;

    public CreateLRU(int size) {
        this.size = size;
        linkedList=new LinkedHashMap(size,0.75f,true){
            @Override
           protected boolean  removeEldestEntry(Map.Entry eldest){
              return   size()>size;
            }
        };


    }

    public void put(int i, int i1) {
        linkedList.put(i,i1);
    }
    public void display(){
        System.out.println(linkedList);
    }
}
