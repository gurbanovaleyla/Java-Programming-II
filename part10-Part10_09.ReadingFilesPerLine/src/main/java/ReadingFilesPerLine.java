
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ReadingFilesPerLine {

    public static void main(String[] args) {
        List<String> lines = ReadingFilesPerLine.read("test.txt");

        lines.forEach(System.out::println);
    }

    public static List<String> read(String file) {
        try {
            return Files.readAllLines(Paths.get(file));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
