
import java.util.*;

public class Check {
    public static void main(String[] args) {
//        List<Integer>list=new ArrayList<>();
//        list.add(1);
//        list.add(2);
//        list.add(3);
//        System.out.println(2);

//        List<Integer>list=new LinkedList<>();
//        list.add(1);
//        list.add(2);
//        list.add(3);
//        list.add(4);
//
//        for(int i=0;i<list.size();i++){
//            System.out.println(list.get(i));
//        }


        Map<Integer,Integer>data=new HashMap<>();
        data.put(1,1);
        data.put(2,2);
        data.put(3,3);

        Iterator<Map.Entry<Integer,Integer>>wow=data.entrySet().iterator();
        for (; wow.hasNext(); ) {
            Map.Entry<Integer,Integer> entry = wow.next();
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

    }





}
