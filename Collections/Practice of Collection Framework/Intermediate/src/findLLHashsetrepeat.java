import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class findLLHashsetrepeat {

    public static void main(String[] args) {
        List<Integer>list= Arrays.asList(1,2,3,4,2,2,4,5);

        Set<Integer>repeated=new LinkedHashSet<>();
         int firstRepetedNo=0;
        for(Integer data:list){
            if(!repeated.add(data)){
               firstRepetedNo=data;
               break;
            }
        }
        System.out.println(firstRepetedNo);
    }
}
