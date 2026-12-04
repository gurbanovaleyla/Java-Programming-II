
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        // Create a new List of Strings
        List<String> names = new List<>();

        // 1. Test add()
        names.add("Leyla");
        names.add("Nihad");
        names.add("Nilay");

        // 2. Test size()
        System.out.println("Size: " + names.size());

        // 3. Test contains()
        System.out.println("Contains Leyla: " + names.contains("Leyla"));
        System.out.println("Contains Ali: " + names.contains("Ali"));

        // 4. Test indexOfValue()
        System.out.println("Index of Nihad: " + names.indexOfValue("Nihad"));

        // 5. Test value()
        System.out.println("Value at index 2: " + names.value(2));

        // 6. Test remove()
        names.remove("Nihad");

        System.out.println("Contains Nihad after removal: " + names.contains("Nihad"));
        System.out.println("Size after removal: " + names.size());

        // 7. Print all remaining elements
        System.out.println("\nRemaining elements:");

        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.value(i));
        }

        // 8. Test automatic array growth
        List<Integer> numbers = new List<>();

        for (int i = 0; i < 25; i++) {
            numbers.add(i);
        }

        System.out.println("\nTesting array growth:");
        System.out.println("Numbers size: " + numbers.size());
        System.out.println("First number: " + numbers.value(0));
        System.out.println("Last number: " + numbers.value(24));

        // 9. Test removing a non-existing element
        numbers.remove(100);
        System.out.println("Size after removing non-existing value: " + numbers.size());
    }
}
