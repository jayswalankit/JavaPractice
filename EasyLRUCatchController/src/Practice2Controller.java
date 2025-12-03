public class Practice2Controller {
    public static void main(String[] args) {
        Practice2 p2=new Practice2(3);
        p2.put(1,1);
        p2.put(2,1);
        p2.put(3,1);
        p2.put(1,3);
        p2.put(1,5);
        p2.put(2,4);
        p2.put(5,5);
        p2.put(4,4);

        p2.get(1);
        p2.display();
    }
}
