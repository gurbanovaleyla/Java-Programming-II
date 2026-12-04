import java.util.ArrayList;
 
public class TodoList {
    private ArrayList<String> list = new ArrayList<>();
 
    public TodoList() {
    }
 
    public void add(String task) {
        list.add(task);
    }
 
    public void print() {
        for (int taskNumber = 1; taskNumber < list.size()+1; taskNumber++) {
            System.out.print(taskNumber + ": " + list.get(taskNumber-1) + "\n");
        }
    }
 
    public void remove(int number) {
        list.remove(number - 1);
        }
        
}