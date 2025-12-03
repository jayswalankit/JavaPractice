import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Two {
    public static void main(String[] args) {
        List<String>names=new ArrayList<>();
        names.add("Ankit");
        names.add("Om");
        names.add("piyush");
        names.add("Om");

        Set<String >duplicates=new HashSet<>(names);
        System.out.println(duplicates);

    }
}
