public class LRUCacheController {
  public   static void main(String[] args) {
   LRUCAtchEasy lruCacheEasy=new LRUCAtchEasy(3);
   lruCacheEasy.put(1,1);
   lruCacheEasy.put(2,2);
   lruCacheEasy.put(3,1);
   lruCacheEasy.put(1,4);
   lruCacheEasy.put(1,5);
   lruCacheEasy.put(3,6);
   lruCacheEasy.put(4,4);

   lruCacheEasy.get(1);
   lruCacheEasy.display();
    }
}
