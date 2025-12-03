import java.util.HashSet;
import java.util.Set;

public class FindUnion_InterSection_DifferenceInSe {

    public static void main(String[] args) {
        Set<String>names=new HashSet<>();
         names.add("Ankit");
         names.add("Abhishek");
         names.add("Ayush");
         names.add("Piyush");

         Set<String>names2=new HashSet<>();
        names2.add("Ankit");
        names2.add("Om");
        names2.add("Alok");

       Set<String>intersection=new HashSet<>(names);
       if(intersection.retainAll(names2)){
           System.out.println("Yes"+" "+intersection);
       }
       else{
           System.out.println("no");
       }

        Set<String>union=new HashSet<>();
         union.addAll(names);
         union.addAll(names2);

        System.out.println(union);

         Set<String >difference=new HashSet<>(names);
         difference.removeAll(names2);
        System.out.println(difference);

        Set<String >difference2=new HashSet<>(names2);
        difference2.removeAll(names);
        System.out.println(difference2);

    }



}
