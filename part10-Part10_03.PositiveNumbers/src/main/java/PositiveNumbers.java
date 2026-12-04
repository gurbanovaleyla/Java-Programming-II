
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class PositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // test your method here
        List<Integer> numbers = new ArrayList<>();
        numbers.add(-5);
        numbers.add(0);
        numbers.add(3);
        numbers.add(-2);
        numbers.add(8);
        numbers.add(1);

        List<Integer> result = positive(numbers);

        System.out.println(result);

    }

    public static List<Integer> positive(List<Integer> numbers) {
        List<Integer> positive = numbers.stream()
                .filter(value -> value > 0)
                .collect(Collectors.toList());

        return positive;

        // or
        // public static List<Integer> positive(List<Integer> numbers) {
        // return numbers.stream()
        // .filter(value -> value > 0)
        // .collect(Collectors.toCollection(ArrayList::new));
        // }
    }

}
