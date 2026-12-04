import java.util.ArrayList;

public class Herd implements Movable {
    private ArrayList<Movable> herdObjects = new ArrayList<>();

    public void addToHerd(Movable movable) {
        herdObjects.add(movable);
    }

    @Override
    public String toString() {
        String result = "";

        for (Movable movable : herdObjects) {
            result += movable + "\n";
        }

        return result;
    }

    @Override
    public void move(int dx, int dy) {
        for (Movable movable : herdObjects) {
            movable.move(dx, dy);
        }
    }
}