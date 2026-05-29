import java.util.LinkedHashMap;
import java.util.Map;

public class SimpleCache<K, V> {
    private final LinkedHashMap<K, V> map;

    public SimpleCache(int maxSize) {
        this.map = new LinkedHashMap<K, V>(maxSize, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                return size() > maxSize;
            }
        };
    }

    public void put(K key, V value) {
        map.put(key, value);
    }

    public V get(K key) {
        return map.get(key);
    }

    public boolean containsKey(K key) {
        return map.containsKey(key);
    }

    public int size() {
        return map.size();
    }

    public void clear() {
        map.clear();
    }

    @Override
    public String toString() {
        return map.toString();
    }

    public static void main(String[] args) {
        SimpleCache<String, Integer> cache = new SimpleCache<>(3);
        cache.put("a", 1);
        cache.put("b", 2);
        cache.put("c", 3);
        System.out.println("Кэш после добавления a, b, c: " + cache);

        cache.put("d", 4);
        System.out.println("Кэш после добавления d: " + cache);
        System.out.println("get('a'): " + cache.get("a"));
        System.out.println("get('b'): " + cache.get("b"));
    }
}
