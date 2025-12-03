public class LRUCacheMiddleController {
    public static void main() {

        LRUCacheMiddle lruCacheMiddle=new LRUCacheMiddle(3);

        lruCacheMiddle.put(1,1);
        System.out.println(lruCacheMiddle.sizeOfMap());
        lruCacheMiddle.display();
    }

    public static class Controller {
        public static void main(String[] args) {

        }
    }
}
