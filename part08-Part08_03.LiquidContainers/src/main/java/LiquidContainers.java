
import java.util.Scanner;
 
public class LiquidContainers {
 
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
 
        int first = 0;
        int second = 0;
 
        System.out.println("First: " + first + "/100");
        System.out.println("Second: " + second + "/100");
 
        while (true) {
            System.out.print("> ");
 
            String input = scan.nextLine();
 
            if (input.equals("quit")) {
                break;
            }
 
            String[] parts = input.split(" ");
 
            String command = parts[0];
            int amount = Integer.valueOf(parts[1]);
 
            if (amount < 0) {
                continue;
            }
 
            if (command.equals("add")) {
                first = first + amount;
 
                if (first > 100) {
                    first = 100;
                }
            }
 
            if (command.equals("move")) {
                if (amount > first) {
                    amount = first;
                }
 
                int space = 100 - second;
 
                if (amount > space) {
                    amount = space;
                }
 
                first = first - amount;
                second = second + amount;
            }
 
            if (command.equals("remove")) {
                if (amount > second) {
                    amount = second;
                }
 
                second = second - amount;
            }
 
            System.out.println("First: " + first + "/100");
            System.out.println("Second: " + second + "/100");
        }
    }
}


