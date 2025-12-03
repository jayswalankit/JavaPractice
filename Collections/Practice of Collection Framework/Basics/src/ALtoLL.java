import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ALtoLL {
    public static void main(String[] args) {
        List<String>names=new ArrayList<>();
        names.add("Ankit");
        names.add("Alok");
        names.add("Om");
        names.add("Piyush");

        List<String>convert=new LinkedList<>(names);
        System.out.println(convert);
    }
}
