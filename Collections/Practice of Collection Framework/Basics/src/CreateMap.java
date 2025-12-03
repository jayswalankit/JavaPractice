import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class CreateMap {
    public static void main(String[] args) {
        Map<Integer,String >StudentId=new HashMap<>();
        StudentId.put(1,"Ankit");
        StudentId.put(2,"piyush");
        StudentId.put(3,"Ayush");
        StudentId.put(4,"Alok");

//        for(Map.Entry<Integer,String>data:StudentId.entrySet()){
//            System.out.println(data.getKey()+" "+ data.getValue());
//        }

        Iterator<Map.Entry<Integer,String>>usingiterator=StudentId.entrySet().iterator();
        while(usingiterator.hasNext()){
            Map.Entry<Integer,String> output=usingiterator.next();
            System.out.println(output);

        }
    }
}
