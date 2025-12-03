import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayLists {
    String name;

    public ArrayLists(String name) {
       this.name=name;
    }

    public static void main(String[] args) {
      List<ArrayLists>list=new ArrayList<>();
      list.add(new ArrayLists("Ankit"));
      list.add(new ArrayLists("Ayush"));
      list.add(new ArrayLists("Abhishek"));

        Iterator<ArrayLists>wow= list.iterator();
        while(wow.hasNext()){
           ArrayLists qwe=wow.next();
            System.out.println(qwe.name);
        }
    }
}
