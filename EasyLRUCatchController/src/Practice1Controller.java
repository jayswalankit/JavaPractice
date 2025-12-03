public class Practice1Controller {

    public static void main(String[] args) {
        Practice1 p1=new Practice1(3);
        p1.put(1,1);
        p1.put(2,2);
        p1.put(3,2);
        p1.put(1,4);
        p1.put(2,4);
        p1.put(3,9);
        p1.put(1,7);
        p1.put(4,4);
        p1.put(5,5);

//        p1.get(1);

        p1.display();
    }
}
