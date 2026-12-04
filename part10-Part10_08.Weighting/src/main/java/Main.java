
public class Main {
    public static void main(String[] args) {
        Item laptop = new Item("Laptop", 3);
        Item book = new Item("Book", 2);
        Item phone = new Item("Phone", 1);

        Suitcase suitcase1 = new Suitcase(10);
        suitcase1.addItem(laptop);
        suitcase1.addItem(book);

        Suitcase suitcase2 = new Suitcase(10);
        suitcase2.addItem(phone);

        Hold hold = new Hold(20);
        hold.addSuitcase(suitcase1);
        hold.addSuitcase(suitcase2);

        System.out.println("Items in suitcase 1:");
        suitcase1.printItems();

        System.out.println("\nItems in the hold:");
        hold.printItems();

        System.out.println("\nTotal hold weight:");
        System.out.println(hold.totalWeight());
    }
}
