
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class MainProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Book> books = new ArrayList<>();

        while (true) {
            System.out.println("Input the name of the book, empty stops: ");
            String bookName = scanner.nextLine();

            if (bookName.equals("")) {
                break;
            }

            System.out.println("Input the age recommendation: ");
            Integer recommendedAge = Integer.valueOf(scanner.nextLine());

            Book book1 = new Book(bookName, recommendedAge);
            books.add(book1);
        }

        int totalBooks = books.size();

        books.sort(Comparator.comparing(Book::getRecommendedAge).thenComparing(Book::getBookName));
        
        System.out.println(totalBooks + " books in total.");
        System.out.println("");
        System.out.println("Books:");

        for (Book book : books) {
            System.out.println(book);
        }

    }

}
