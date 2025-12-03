public class SixController {
    public static void main(String[] args) {
        Six obj=new Six(3);
        obj.put(1,1);
        obj.put(2,1);
        obj.put(3,1);
        obj.put(4,1);
        obj.put(1,4);

        obj.display();
    }
}
