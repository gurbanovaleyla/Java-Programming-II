
public class MainProgram {

    public static void main(String[] args) {
        // you can create test code here. Call the methods that you'll implement
        // during the course of this exercise

        Checker checker = new Checker();

        // Test isDayOfWeek()
        System.out.println(checker.isDayOfWeek("tue")); // true
        System.out.println(checker.isDayOfWeek("abc")); // false

        // Test allVowels()
        System.out.println(checker.allVowels("oi")); // true
        System.out.println(checker.allVowels("queue")); // false
        System.out.println(checker.allVowels("hello")); // false

        // Test timeOfDay()
        System.out.println(checker.timeOfDay("17:23:05")); // true
        System.out.println(checker.timeOfDay("00:00:00")); // true
        System.out.println(checker.timeOfDay("23:59:59")); // true
        System.out.println(checker.timeOfDay("33:33:33")); // false
        System.out.println(checker.timeOfDay("24:00:00")); // false
        System.out.println(checker.timeOfDay("12:60:00")); // false
    }
}
