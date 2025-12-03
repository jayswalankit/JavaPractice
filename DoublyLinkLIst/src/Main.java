public class Main {
    public static void main(String[] args) {
        DDLCacheLRU cache = new DDLCacheLRU(3);

        cache.put(1, 10);
        cache.put(2, 20);

        cache.put(3, 30);


        cache.put(2, 200);

        cache.put(4, 40);

        cache.printCache();
    }
}