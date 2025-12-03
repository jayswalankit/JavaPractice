import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class removeInHashMap {
    public static void main(String[] args) {
        Map<Integer,Integer>maps=new HashMap<>();
        maps.put(1,2);
        maps.put(2,2);
        maps.put(3,2);
        maps.put(4,2);

        Iterator<Map.Entry<Integer,Integer>>obj=maps.entrySet().iterator();
        while(obj.hasNext()){
            Map.Entry<Integer,Integer>data=obj.next();
            if(data.getKey()%2==0){
                obj.remove();
            }

        }
        System.out.println(maps);
    }
}
