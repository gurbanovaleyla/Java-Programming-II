public class MisplacingBox extends Box {

    public MisplacingBox() {

    }

    @Override
    public void add(Item item) {
        // Items are accepted but not stored.
    }

    @Override
    public boolean isInBox(Item item) {
        return false;
    }
}
