import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Students {
    String name;
    int age;

    // Constructor
    Students(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }


}
public class sortByAge {

    public static void main(String[] args) {
        List<Students>list=new ArrayList<>();
        list.add(new Students("Ankit",13));
        list.add(new Students("Ayushh",13));
//        list.sort(Comparator.comparing(Students::getAge).thenComparing(Students::getName));
        list.sort(Comparator.comparing(Students::getAge).thenComparing(Students::getName));

        for(Students stu:list){
            System.out.println(stu.name+" "+stu.age);
        }
    }
}
