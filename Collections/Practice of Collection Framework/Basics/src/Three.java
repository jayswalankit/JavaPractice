import java.util.ArrayList;
import java.util.List;

public class Three {
    public static void main(String[] args) {
        List<String>names=new ArrayList<>();
        names.add("Ankit");
        names.add("Ayush");
        names.add("Abhishek");
        names.add("Alok");

        System.out.println(names.contains("Ankit"));
    }
}
