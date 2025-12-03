import java.util.Map;

public class LrUController {
    public static void main(String[] args) {
        CreateLRU obj=new CreateLRU(3);
        obj.put(1,2);
        obj.put(2,2);
        obj.put(3,2);
        obj.put(4,2);
        obj.put(1,6);
        obj.put(2,5);

        obj.display();

    }
}
