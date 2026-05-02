import java.util.LinkedList;

public class HashMapBuckets {

    // ── Node: stores a key-value pair ─────────────────────────────────────────
    static class Node {
        String key;
        int    value;
        Node   next;

        Node(String key, int value) {
            this.key   = key;
            this.value = value;
            this.next  = null;
        }
    }

    // ── Custom HashMap with fixed capacity ────────────────────────────────────
    static class CustomHashMap {
        private final int    capacity;
        private final Node[] buckets;

        CustomHashMap(int capacity) {
            this.capacity = capacity;
            this.buckets  = new Node[capacity];
        }

        // Compute bucket index using Java's hashCode
        private int getBucketIndex(String key) {
            int hash = key.hashCode();
            // Handle negative hashCodes (Math.abs not always safe; use & mask)
            return Math.abs(hash % capacity);
        }

        // Insert (chaining for collisions)
        public void put(String key, int value) {
            int index = getBucketIndex(key);
            Node newNode = new Node(key, value);

            if (buckets[index] == null) {
                buckets[index] = newNode;
            } else {
                // Append to end of chain
                Node current = buckets[index];
                while (current.next != null) {
                    current = current.next;
                }
                current.next = newNode;
            }
        }

        // Print all buckets
        public void printBuckets() {
            for (int i = 0; i < capacity; i++) {
                if (buckets[i] == null) {
                    System.out.println("null");
                } else {
                    StringBuilder sb = new StringBuilder("[");
                    Node current = buckets[i];
                    while (current != null) {
                        sb.append(current.key).append(":").append(current.value);
                        if (current.next != null) sb.append(" ");
                        current = current.next;
                    }
                    sb.append("]");
                    System.out.println(sb.toString());
                }
            }
        }
    }

    // ── Main ──────────────────────────────────────────────────────────────────
    public static void main(String[] args) {

        CustomHashMap map = new CustomHashMap(8);

        // Insert entries in order
        map.put("hi",   9);
        map.put("mom",  8);
        map.put("d",    6);
        map.put("foo",  3);
        map.put("ach",  4);
        map.put("cbba", 5);
        map.put("edf",  7);

        System.out.println("HashMap Bucket Distribution:");
        System.out.println("----------------------------");
        map.printBuckets();
    }
}
