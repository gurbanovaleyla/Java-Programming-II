
import java.util.ArrayList;

public class HashMap<K, V> {

    private ArrayList<ArrayList<Pair<K, V>>> values;
    private int size;

    public HashMap() {
        this.values = new ArrayList<>();

        for (int i = 0; i < 32; i++) {
            values.add(null);
        }

        this.size = 0;
    }

    public V get(K key) {
        int hashValue = Math.floorMod(key.hashCode(), values.size());

        ArrayList<Pair<K, V>> list = values.get(hashValue);

        if (list == null) {
            return null;
        }

        for (Pair<K, V> pair : list) {
            if (pair.getKey().equals(key)) {
                return pair.getValue();
            }
        }

        return null;
    }

    public void add(K key, V value) {
        int hashValue = Math.floorMod(key.hashCode(), values.size());

        if (values.get(hashValue) == null) {
            values.set(hashValue, new ArrayList<>());
        }

        ArrayList<Pair<K, V>> list = values.get(hashValue);

        for (Pair<K, V> pair : list) {
            if (pair.getKey().equals(key)) {
                pair.setValue(value);
                return;
            }
        }

        list.add(new Pair<>(key, value));
        size++;

        if ((double) size / values.size() > 0.75) {
            grow();
        }
    }

    public V remove(K key) {
        int hashValue = Math.floorMod(key.hashCode(), values.size());

        ArrayList<Pair<K, V>> list = values.get(hashValue);

        if (list == null) {
            return null;
        }

        for (int i = 0; i < list.size(); i++) {
            Pair<K, V> pair = list.get(i);

            if (pair.getKey().equals(key)) {
                list.remove(i);
                size--;
                return pair.getValue();
            }
        }

        return null;
    }

    private void grow() {
        ArrayList<ArrayList<Pair<K, V>>> newValues = new ArrayList<>();

        for (int i = 0; i < values.size() * 2; i++) {
            newValues.add(null);
        }

        for (ArrayList<Pair<K, V>> list : values) {
            if (list == null) {
                continue;
            }

            for (Pair<K, V> pair : list) {
                int hashValue = Math.floorMod(
                    pair.getKey().hashCode(),
                    newValues.size()
                );

                if (newValues.get(hashValue) == null) {
                    newValues.set(hashValue, new ArrayList<>());
                }

                newValues.get(hashValue).add(pair);
            }
        }

        values = newValues;
    }

    public int size() {
        return size;
    }

    private static class Pair<K, V> {

        private K key;
        private V value;

        public Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() {
            return key;
        }

        public V getValue() {
            return value;
        }

        public void setValue(V value) {
            this.value = value;
        }
    }
}
