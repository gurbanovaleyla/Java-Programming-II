public class Main {
    public static void main(String[] args) {
        // Using the interface type
        TacoBox box1 = new TripleTacoBox();
        TacoBox box2 = new CustomTacoBox(5);

        // Using each class's own type
        TripleTacoBox box3 = new TripleTacoBox();
        CustomTacoBox box4 = new CustomTacoBox(10);

        System.out.println(box1.tacosRemaining()); // 3
        System.out.println(box2.tacosRemaining()); // 5
        System.out.println(box3.tacosRemaining()); // 3
        System.out.println(box4.tacosRemaining()); // 10

        box1.eat();
        box4.eat();

        System.out.println(box1.tacosRemaining()); // 2
        System.out.println(box4.tacosRemaining()); // 9
    }
}