
public class Main {

    public static void main(String[] args) {
        // test your classes here

        Box smallBox = new Box(5);
        smallBox.add(new Book("Robert Martin", "Clean Code", 1));
        smallBox.add(new CD("Pink Floyd", "Dark Side of the Moon", 1973));

        Box bigBox = new Box(10);
        bigBox.add(smallBox);
        bigBox.add(new Book("Kent Beck", "Test Driven Development", 2));

        System.out.println(smallBox);
        System.out.println(bigBox);
    }

}
