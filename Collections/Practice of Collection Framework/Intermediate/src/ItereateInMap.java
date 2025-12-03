import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ItereateInMap {
    public static void main(String[] args) {
        Map<Integer,Integer>iterate=new HashMap<>();
        iterate.put(1,1);
        iterate.put(2,1);
        iterate.put(3,1);
        iterate.put(4,1);

        // iterate using for each...
//        for(Map.Entry<Integer,Integer>obj: iterate.entrySet()){
//            System.out.println(obj);
//        }

        // iterate using Iteratoin
//        Iterator<Map.Entry<Integer,Integer>>obj=iterate.entrySet().iterator();
//        while(obj.hasNext()){
//           Map.Entry<Integer,Integer>tem=obj.next();
//            System.out.println(tem);
//        }
       // iterate using forEach map
//     iterate.forEach((key,value)-> System.out.println(key+" "+value));

        // iterate using map.key

//        for(Integer key:iterate.keySet()){
//            System.out.println(iterate.get(key));
//        }

        // iterate using map.value

//        for (Integer value : iterate.values()) {
//            System.out.println(iterate.get(value));
//        }

        iterate.forEach((key,value)-> System.out.println(key+" "+value));


    }


}
