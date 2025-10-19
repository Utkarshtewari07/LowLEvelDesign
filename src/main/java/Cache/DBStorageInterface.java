package Cache;

public interface DBStorageInterface<K,V>{

    void write();
    void get();
    void remove();
}
