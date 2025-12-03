import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Practice4 {
    int size;
    LinkedList<Four> four = new LinkedList<>();
    Map<Integer, Integer> fourr = new HashMap<>(size);

    public Practice4(int size) {
        this.size = size;
        four=new LinkedList<>();
        fourr =new HashMap<>(3);
    }

    public void put(int i, int i1) {
        if (fourr.containsKey(i)) {
          four.removeIf(four1 -> four1.key==i);
          fourr.remove(i);

          four.addLast(new Four(i,i1));
          fourr.put(i,i1);
        }

        else if(fourr.size()>=size){
            Four four1=four.removeFirst();
            fourr.remove(four1.key);
        }
         four.addLast(new Four(i,i1));
        fourr.put(i,i1);

    }

    public void diisplay(){
        System.out.println(fourr);
    }
}
