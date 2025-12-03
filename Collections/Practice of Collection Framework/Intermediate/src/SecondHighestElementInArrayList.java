import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SecondHighestElementInArrayList {
    public static void main(String[] args) {
        List<Integer>list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(20);
        list.add(12);
        list.add(0);

//     int first=Integer.MAX_VALUE;
//     int last=Integer.MIN_VALUE;
//     int second=0;
//     for(int num:list){
//         if(num>last){
//             second=first;
//             first=num;
//
//         }
//         else if(num>second&&num<first){
//             second=num;
//         }
//     }
//        System.out.println(second);

Collections.sort(list);

        System.out.println(list.get(list.size()-2));


    }
}
