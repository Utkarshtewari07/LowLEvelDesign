package Cache;

public interface CacheStorageInterface<K,V> {

    void get();
    void update();
    void insert();
    boolean containsKey();
    int size();
    void remove();

}
