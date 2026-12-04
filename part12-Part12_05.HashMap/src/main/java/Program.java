
public class Program {

    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();

        // Test 1: Adding elements
        map.add("apple", 10);
        map.add("banana", 20);
        map.add("orange", 30);

        System.out.println("Test 1 - Adding:");
        System.out.println(map.get("apple"));   // 10
        System.out.println(map.get("banana"));  // 20
        System.out.println(map.get("orange"));  // 30

        // Test 2: Updating an existing key
        map.add("apple", 100);

        System.out.println("\nTest 2 - Updating:");
        System.out.println(map.get("apple"));   // 100
        System.out.println(map.size());         // 3

        // Test 3: Searching for a missing key
        System.out.println("\nTest 3 - Missing key:");
        System.out.println(map.get("grape"));   // null

        // Test 4: Removing an element
        System.out.println("\nTest 4 - Removing:");
        System.out.println(map.remove("banana")); // 20
        System.out.println(map.get("banana"));    // null
        System.out.println(map.size());           // 2

        // Test 5: Removing a missing key
        System.out.println("\nTest 5 - Missing removal:");
        System.out.println(map.remove("grape"));  // null

        // Test 6: Growing the hash map
        System.out.println("\nTest 6 - Growing:");

        for (int i = 0; i < 100; i++) {
            map.add("key" + i, i);
        }

        System.out.println(map.get("key50"));  // 50
        System.out.println(map.get("key99"));  // 99
        System.out.println(map.size());        // 102

        System.out.println("\nAll tests completed.");
    }
}
