import java.util.ArrayList;
import java.util.List;

class CustomException extends Exception{
    CustomException(String messege){
        super(messege);
    }
}

public class ImplementStackUsingArrayList {

    static ArrayList<Integer>list=new ArrayList<>();

    public  static void push(int i){
//      list.addLast(i);
        list.add(i);
    }

    public static void pop() throws CustomException  {
        if(!list.isEmpty()){
//            list.removeLast();
            list.remove(list.size()-1);
        }
       else{
            throw new CustomException("Stack is empty plzzz insert element first");
        }
    }

    public static  void peek(){
        if(!list.isEmpty()){
            System.out.println(list.getLast());
            System.out.println(list.get(list.size()-1));
        }
        else{
            System.out.println("List is empty please insert first");
        }
    }
    public static void main(String[] args) {
//        push(1);
//        push(2);
//        push(3);
        try{
            pop();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        peek();

    }
}
