package generics.classtypes;

import java.security.Key;

public class Pair<K,V> {
    private K Key;
    private V value;

    public Pair(K Key,V value) {
        this.Key= Key;
        this.value=value;
    }
    public K getKey() {
        return Key;
    }
    public V getValue(){
        return value;
    }
}
