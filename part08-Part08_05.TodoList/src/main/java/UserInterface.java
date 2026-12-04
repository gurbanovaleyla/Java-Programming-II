import java.util.Scanner;
 
public class UserInterface {
    private final TodoList list;
    private final Scanner scanner;
    
    public UserInterface(TodoList list, Scanner scanner) {
        this.list = list;
        this.scanner = scanner;
    }
 
    public void start() {
        while (true) { 
            System.out.println("Command: ");
            String command = scanner.nextLine();
            if(command.equals("stop")) {
                break;
            }
            if (command.equals("add")) {
                System.out.println("To add: ");
                String toAdd = scanner.nextLine();
                list.add(toAdd);
            }
            if (command.equals("list")) {
                list.print();
            }
            if (command.equals("remove")) {
                System.out.println("Which one is removed? ");
                int removedId = Integer.parseInt(scanner.nextLine());
                list.remove(removedId);
            }
 
 
        }
    }
}