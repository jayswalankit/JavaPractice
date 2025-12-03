import java.util.*;

public class SortByMArks {

    public static void main(String[] args) {
        List<Student>list=new ArrayList<>();
        list.add(new Student("Ankit",1,10.4f));
        list.add(new Student("Ayush",2,8.4f));
        list.add(new Student("Abhishek",3,12.4f));
        list.add(new Student("piyush",4,10.5f));

//        Collections.sort(list, Comparator.comparingDouble(Student::getMarks).reversed());
//        list.sort(Comparator.comparing(Student::getMarks).reversed());
        Collections.sort(list, Comparator.comparing(Student::getMarks).reversed());
        Iterator<Student>detail= list.iterator();
        while(detail.hasNext()){
            Student data=detail.next();
            System.out.println(data.studentName+" "+data.id+" "+data.marks);
        }
    }
}
