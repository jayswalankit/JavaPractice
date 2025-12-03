import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class CheckValue {
    public static void main(String[] args) {
        Set<Integer>value=new LinkedHashSet<>();
        value.add(1);
        value.add(2);
        value.add(13);
        value.add(14);
        value.add(15);
        value.add(16);
        System.out.println( value.contains(13));
    }
}
