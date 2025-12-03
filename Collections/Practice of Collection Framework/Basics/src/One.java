import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class One {
    public static void main(String[] args) {
        List<String>names=new ArrayList<>();
        names.add("Ankit");
        names.add("Ayush");
        names.add("Abhishek");
        names.add("Azad");

        Iterator<String>list= names.iterator();
        while(list.hasNext()){
            String output=list.next();
            System.out.println(output);
        }
    }
}